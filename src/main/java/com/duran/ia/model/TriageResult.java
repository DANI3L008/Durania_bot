package com.duran.ia.model;

public class TriageResult {
    private String severity;
    private String explanation;
    private String guideKey;

    public TriageResult() {}

    public TriageResult(String severity, String explanation, String guideKey) {
        this.severity = severity;
        this.explanation = explanation;
        this.guideKey = guideKey;
    }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }

    public String getGuideKey() { return guideKey; }
    public void setGuideKey(String guideKey) { this.guideKey = guideKey; }
}
