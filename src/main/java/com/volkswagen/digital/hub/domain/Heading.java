package com.volkswagen.digital.hub.domain;

import java.util.Arrays;

public enum Heading {
    NORTH('N'),
    EAST('E'),
    SOUTH('S'),
    WEST('W');
    private final char code;

    Heading(char code) {
        this.code = code;
    }

    public static Heading fromCode(char code) {
        return Arrays.stream(Heading.values())
                .filter(heading -> heading.code == code)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        String.format("Invalid heading code: '%c'. Expected N, E, S, or W.", code)));
    }

    public char getCode() {
        return code;
    }
}
