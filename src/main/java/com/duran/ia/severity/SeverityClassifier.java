package com.duran.ia.severity;

import com.duran.ia.model.EmergencyCase;
import com.duran.ia.model.TriageResult;
import org.springframework.stereotype.Component;

@Component
public class SeverityClassifier {

    public TriageResult classify(EmergencyCase c) {
        String notes = c.getNotes() == null ? "" : c.getNotes().toLowerCase();

        if (notes.contains("incendio") || notes.contains("fuego")) {
            return new TriageResult("HIGH", "Posible incendio activo. Evacuar zona y llamar bomberos.", "incendio");
        }
        if (notes.contains("sismo") || notes.contains("temblor")) {
            return new TriageResult("MEDIUM", "Revisa daño estructural y personas atrapadas.", "sismo");
        }
        if (notes.contains("choque") || notes.contains("accidente")) {
            return new TriageResult("HIGH", "Choque vehicular potencialmente grave. Llama a emergencias.", "choque");
        }
        if (notes.contains("desmay") || notes.contains("inconsciente")) {
            return new TriageResult("MEDIUM", "Persona inconsciente, revisa respiración y pulso.", "desmayo");
        }
        if (notes.contains("dolor") || notes.contains("herid")) {
            return new TriageResult("LOW", "Lesión o dolor sin signos críticos aparentes.", "medico_general");
        }
        // default
        return new TriageResult("LOW", "Incidente sin factores críticos.", "default");
    }
}
