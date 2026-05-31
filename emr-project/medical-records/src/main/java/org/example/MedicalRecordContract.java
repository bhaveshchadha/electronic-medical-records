package org.example;

import com.owlike.genson.Genson;

import org.hyperledger.fabric.contract.Context;
import org.hyperledger.fabric.contract.ContractInterface;

import org.hyperledger.fabric.contract.annotation.Contract;
import org.hyperledger.fabric.contract.annotation.Default;
import org.hyperledger.fabric.contract.annotation.Transaction;

import org.hyperledger.fabric.shim.ChaincodeStub;

@Contract(name = "MedicalRecordContract")
@Default
public class MedicalRecordContract implements ContractInterface {

    private final Genson genson = new Genson();

    @Transaction
    public void createMedicalRecord(
            Context ctx,
            String patientId,
            String patientName,
            String diagnosis,
            String treatment,
            String visitDate) {

        ChaincodeStub stub = ctx.getStub();

        MedicalRecord record =
                new MedicalRecord(
                        patientId,
                        patientName,
                        diagnosis,
                        treatment,
                        visitDate);

        stub.putStringState(
                patientId,
                genson.serialize(record));
    }

    @Transaction
    public void updateMedicalRecord(
            Context ctx,
            String patientId,
            String diagnosis,
            String treatment,
            String visitDate) {

        ChaincodeStub stub = ctx.getStub();

        String existing =
                stub.getStringState(patientId);

        if (existing.isEmpty()) {
            throw new RuntimeException("Record not found");
        }

        MedicalRecord oldRecord =
                genson.deserialize(
                        existing,
                        MedicalRecord.class);

        MedicalRecord updated =
                new MedicalRecord(
                        patientId,
                        oldRecord.getPatientName(),
                        diagnosis,
                        treatment,
                        visitDate);

        stub.putStringState(
                patientId,
                genson.serialize(updated));
    }

    @Transaction
    public String viewMedicalRecord(
            Context ctx,
            String patientId) {

        return ctx.getStub()
                .getStringState(patientId);
    }
}
