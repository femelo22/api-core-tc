package com.fastfood.api.commons.exceptions;

public record ErrorMessage(
        String path,
        int statusCode,
        String errorMessage
) {
}
