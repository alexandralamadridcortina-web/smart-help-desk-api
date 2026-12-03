package com.company.smarthelpdesk.domain.model.comment;
import java.util.Objects;
public final class Comment {
    private final String content;
    public Comment(String content) {
        Objects.requireNonNull(content, "Comment content is required");
        if (content.isBlank()) {
            throw new IllegalArgumentException(
                    "Comment cannot be blank"
            );
        }
        if (content.length() > 2000) {
            throw new IllegalArgumentException(
                    "Comment cannot exceed 2000 characters"
            );
        }
        this.content = content;
    }
    public String getContent() {
        return content;
    }
}