package com.duran.ia.model;

import java.util.List;

public class EmergencyCase {
    private String caseId;
    private String phone;
    private List<String> victims;
    private String notes;
    private TriageResult triage;

    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public List<String> getVictims() { return victims; }
    public void setVictims(List<String> victims) { this.victims = victims; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public TriageResult getTriage() { return triage; }
    public void setTriage(TriageResult triage) { this.triage = triage; }
}
