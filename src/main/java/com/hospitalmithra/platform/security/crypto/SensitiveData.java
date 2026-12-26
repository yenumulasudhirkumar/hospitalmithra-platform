package com.hospitalmithra.platform.security.crypto;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Documents fields that require encryption, masking, or explicit access controls. */
@Target({ElementType.FIELD, ElementType.RECORD_COMPONENT, ElementType.PARAMETER})
@Retention(RetentionPolicy.SOURCE)
public @interface SensitiveData {
    Category value();

    enum Category { HEALTH, ABHA_IDENTIFIER, IDENTITY, CONTACT, SECRET }
}
