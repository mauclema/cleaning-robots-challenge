package com.volkswagen.digital.hub.domain;

public class Robot {
    private Navigator navigator;

    public Robot(Navigator navigator) {
        this.navigator = navigator;
    }

    public String runInstruction(char instructionCode){
        Instruction instruction = Instruction.fromCode(instructionCode);
        Navigator nextNavigator = calculateMove(instruction);
        this.navigator = nextNavigator;

        return this.navigator.formattedLocation();
    }
    private Navigator calculateMove(Instruction instruction) {
        return switch (instruction) {
            case LEFT -> this.navigator.spinLeft();
            case RIGHT -> this.navigator.spinRight();
            case MOVE -> this.navigator.moveForward();
        };
    }

    public String getFormattedPosition(){
        return this.navigator.formattedLocation();
    }

}
