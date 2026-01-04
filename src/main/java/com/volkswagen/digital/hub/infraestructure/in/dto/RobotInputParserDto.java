package com.volkswagen.digital.hub.infraestructure.in.dto;

import com.volkswagen.digital.hub.domain.*;

import java.util.List;

public record RobotInputParserDto(
        WorkSpace workSpace,
        List<DeployedRobotInstructions> deployedRobotsInstructions
) {
}
