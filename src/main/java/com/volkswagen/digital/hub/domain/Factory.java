package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.exception.RobotCollisionException;
import com.volkswagen.digital.hub.domain.exception.WorkSpaceLimitException;
import com.volkswagen.digital.hub.domain.valueObject.Pose;

import java.util.List;

public class Factory {
    private final WorkSpace workSpace;
    private final List<DeployedRobotInstructions> deployedRobostInstructions;

    public Factory(WorkSpace workSpace, List<DeployedRobotInstructions> deployedRobostInstructions) {
        this.workSpace = workSpace;
        this.deployedRobostInstructions = deployedRobostInstructions;
    }

    public List<Pose> cleanFloor() {

        return deployedRobostInstructions.stream()
                .map(this::clean)
                .toList();
    }

    private Pose clean(DeployedRobotInstructions robotToInstruction) {
        Robot robot = robotToInstruction.deployedRobot();
        robotToInstruction.instructions()
                .forEach(i -> robot.runInstruction(i, workSpace));
        workSpace.parkRobot(robot.pose().coordinates());

        return robot.pose();
    }
}
