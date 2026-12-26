package com.hospitalmithra.platform.interoperability;

public interface InteroperabilityAdapter<TRequest, TResponse> {
    InteroperabilityFormat format();
    TResponse exchange(TRequest request, InteroperabilityContext context);
}
