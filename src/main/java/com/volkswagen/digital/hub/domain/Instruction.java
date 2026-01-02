package com.volkswagen.digital.hub.domain;

import java.util.Arrays;

public enum Instruction {
    LEFT('L'),
    RIGHT('R'),
    MOVE('M');

    private final char code;

    Instruction(char code) {
        this.code = code;
    }

    public static Instruction fromCode(char code) {
        return Arrays.stream(Instruction.values())
                .filter(instruction -> instruction.code == code)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        String.format("Invalid instruction code: '%c'. Expected L, R, or M.", code)));

    }

    public char getCode() {
        return code;
    }
}
