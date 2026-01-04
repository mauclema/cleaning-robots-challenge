package com.volkswagen.digital.hub.domain;

import java.util.List;

public record DeployedRobotInstructions(
        Robot deployedRobot,
        List<Instruction> instructions
) {
}
