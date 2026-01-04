package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Pose;

public class Robot {
    private Navigator navigator;

    public Robot(Navigator navigator) {
        this.navigator = navigator;
    }

    public void runInstruction(Instruction instruction, WorkSpace workSpace){
        Navigator nextNavigator = calculateMove(instruction);
        workSpace.validateMove(nextNavigator.currentPosition());
        this.navigator = nextNavigator;
    }

    private Navigator calculateMove(Instruction instruction) {
        return switch (instruction) {
            case LEFT -> this.navigator.spinLeft();
            case RIGHT -> this.navigator.spinRight();
            case MOVE -> this.navigator.moveForward();
        };
    }

    public Pose pose(){
        return this.navigator.pose();
    }

}
