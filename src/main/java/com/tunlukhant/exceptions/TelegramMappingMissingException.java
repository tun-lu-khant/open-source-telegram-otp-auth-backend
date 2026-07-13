package com.tunlukhant.exceptions;

public class TelegramMappingMissingException extends RuntimeException{
    public TelegramMappingMissingException(String message) {
        super(message);
    }
}
