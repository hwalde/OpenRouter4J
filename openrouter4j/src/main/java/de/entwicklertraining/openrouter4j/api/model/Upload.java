package de.entwicklertraining.openrouter4j.api.model;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** A file sent in a form upload. */
public final class Upload {

    private final byte[] content;
    private final String name;

    private Upload(byte[] content, String name) {
        if (name == null || name.isEmpty() || name.matches("(?s).*[\\r\\n\"].*")) {
            throw new IllegalArgumentException("invalid file name: " + name);
        }
        this.content = content.clone();
        this.name = name;
    }

    /** Reads the file from disk. */
    public static Upload of(Path file) {
        try {
            return new Upload(Files.readAllBytes(file), file.getFileName().toString());
        } catch (IOException e) {
            throw new UncheckedIOException("cannot read file " + file, e);
        }
    }

    public static Upload of(byte[] content, String fileName) {
        return new Upload(content, fileName);
    }

    public String name() {
        return name;
    }

    /** @return the content as Base64 text, for operations that take files inside JSON */
    public String base64() {
        return java.util.Base64.getEncoder().encodeToString(content);
    }

    byte[] content() {
        return content;
    }
}
