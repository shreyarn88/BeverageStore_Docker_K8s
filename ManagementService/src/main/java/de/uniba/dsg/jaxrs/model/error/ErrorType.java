package de.uniba.dsg.jaxrs.model.error;


import jakarta.xml.bind.annotation.XmlEnum;

@XmlEnum(String.class)
public enum ErrorType {
    INVALID_PARAMETER,
    BAD_REQUEST,

    NOT_FOUND,

    VALIDATION_ERROR,

    CUSTOM_INTERNAL_SERVER_ERROR
}
