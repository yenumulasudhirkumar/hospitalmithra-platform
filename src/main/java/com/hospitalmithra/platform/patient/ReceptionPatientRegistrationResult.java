package com.hospitalmithra.platform.patient;

public record ReceptionPatientRegistrationResult(String patientId, String status, boolean possibleDuplicate) { }
