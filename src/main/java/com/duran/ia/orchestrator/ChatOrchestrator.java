package com.duran.ia.orchestrator;

import com.duran.ia.model.EmergencyCase;
import com.duran.ia.model.TriageResult;
import com.duran.ia.ner.NerService;
import com.duran.ia.repository.InMemoryCaseRepository;
import com.duran.ia.rag.RagService;
import com.duran.ia.severity.SeverityClassifier;
import com.duran.ia.sender.WhatsAppMessageSender;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ChatOrchestrator {

    private final InMemoryCaseRepository repo;
    private final NerService ner;
    private final SeverityClassifier classifier;
    private final RagService rag;
    private final WhatsAppMessageSender waSender;

    public ChatOrchestrator(
            InMemoryCaseRepository repo,
            NerService ner,
            SeverityClassifier classifier,
            RagService rag,
            WhatsAppMessageSender waSender
    ) {
        this.repo = repo;
        this.ner = ner;
        this.classifier = classifier;
        this.rag = rag;
        this.waSender = waSender;
    }

    public String handleMessage(String phoneNumberId, String sender, String text) {
        if (text == null) text = "";

        EmergencyCase c = new EmergencyCase();
        c.setCaseId(UUID.randomUUID().toString());
        c.setPhone(ner.extractPhone(text));
        c.setVictims(ner.extractVictims(text));
        c.setNotes(text);

        TriageResult result = classifier.classify(c);
        c.setTriage(result);

        repo.save(c);

        String reply =
                "🚨 *Caso registrado*\n" +
                        "🔎 Severidad: *" + result.getSeverity() + "*\n" +
                        "📘 Explicación: " + result.getExplanation() + "\n\n" +
                        "🩺 *Guía recomendada:*\n" +
                        rag.getGuide(result.getGuideKey());

        // si hay WA configurado, intentar enviar
        if (waSender != null) {
            boolean ok = waSender.sendText(phoneNumberId, sender, reply);
            if (!ok) {
                System.out.println("[ORCHESTRATOR] No fue posible enviar por WA.");
            }
        }

        return reply;
    }
}
