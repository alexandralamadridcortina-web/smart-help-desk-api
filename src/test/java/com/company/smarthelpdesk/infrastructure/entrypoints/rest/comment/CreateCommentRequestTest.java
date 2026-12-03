package com.company.smarthelpdesk.infrastructure.entrypoints.rest.comment;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CreateCommentRequestTest {
    private final ValidatorFactory factory =
            Validation.buildDefaultValidatorFactory();

    private final Validator validator = factory.getValidator();
    @Test
    void shouldAcceptValidComment() {
        CreateCommentRequest request =
                new CreateCommentRequest("El problema fue solucionado.");
        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectEmptyComment() {
        CreateCommentRequest request =
                new CreateCommentRequest("");
        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectWhitespaceOnlyComment() {
        CreateCommentRequest request =
                new CreateCommentRequest("   ");
        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectNullComment() {
        CreateCommentRequest request =
                new CreateCommentRequest(null);
        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectCommentLongerThan2000Characters() {
        CreateCommentRequest request =
                new CreateCommentRequest("A".repeat(2001));
        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldAcceptCommentWithExactly2000Characters() {
        CreateCommentRequest request =
                new CreateCommentRequest("A".repeat(2000));
        assertTrue(validator.validate(request).isEmpty());
    }
}
