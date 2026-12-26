package com.hospitalmithra.platform.interoperability;

/** Maps canonical HospitalMithra data to a specific FHIR implementation guide. */
public interface FhirResourceMapper<T> {
    String resourceType();
    T toFhir(T canonicalValue, InteroperabilityContext context);
    T fromFhir(T resource, InteroperabilityContext context);
}
