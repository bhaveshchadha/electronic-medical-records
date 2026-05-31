package org.example;

public class MedicalRecord {

    private String patientId;
    private String patientName;
    private String diagnosis;
    private String treatment;
    private String visitDate;

    public MedicalRecord() {
    }

    public MedicalRecord(
            String patientId,
            String patientName,
            String diagnosis,
            String treatment,
            String visitDate) {

        this.patientId = patientId;
        this.patientName = patientName;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.visitDate = visitDate;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getVisitDate() {
        return visitDate;
    }
}
