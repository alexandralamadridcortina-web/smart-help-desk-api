package com.company.smarthelpdesk.domain.model.comment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommentTest {
    @Test
    void shouldCreateValidComment() {
        Comment comment = new Comment(
                "El problema fue solucionado correctamente."
        );
        assertEquals(
                "El problema fue solucionado correctamente.",
                comment.getContent()
        );
    }

    @Test
    void shouldRejectEmptyComment() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Comment("")
        );
        assertEquals(
                "Comment cannot be blank",
                exception.getMessage()
        );
    }

    @Test
    void shouldRejectWhitespaceOnlyComment() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Comment("   ")
        );
    }

    @Test
    void shouldRejectNullComment() {
        assertThrows(
                NullPointerException.class,
                () -> new Comment(null)
        );
    }

    @Test
    void shouldRejectCommentLongerThan2000Characters() {
        String content = "A".repeat(2001);
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Comment(content)
        );
        assertEquals(
                "Comment cannot exceed 2000 characters",
                exception.getMessage()
        );
    }

    @Test
    void shouldAcceptCommentWithExactly2000Characters() {
        String content = "A".repeat(2000);
        Comment comment = new Comment(content);
        assertEquals(2000, comment.getContent().length());
    }
}
