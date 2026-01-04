package com.volkswagen.digital.hub.infraestructure.in.mapper;

import com.volkswagen.digital.hub.domain.*;
import com.volkswagen.digital.hub.domain.valueObject.*;
import com.volkswagen.digital.hub.infraestructure.in.dto.RobotInputParserDto;

import java.util.ArrayList;
import java.util.List;

public final class RobotInputParserMapper {
    private RobotInputParserMapper() {
    }

    public static RobotInputParserDto parse(String input){
        String[] lines = input.trim().split("\\R+");

        if (lines.length < 3) {
            throw new IllegalArgumentException("At least 3 lines are required.");
        }

        WorkSpace workSpace = createWorkSpace(lines);

        List<DeployedRobotInstructions> deployedRobotsInstructions = new ArrayList<>();

        for (int i = 1; i < lines.length; i += 2) {
            if (i + 1 >= lines.length) break;

            Robot robot = createNewRobot(lines[i]);
            List<Instruction> instructions = lines[i + 1].trim().chars()
                    .mapToObj(c -> Instruction.fromCode((char) c))
                    .toList();
            deployedRobotsInstructions.add(new DeployedRobotInstructions(robot, instructions));
        }

        return new RobotInputParserDto(
                workSpace,
                deployedRobotsInstructions
        );

    }

    private static WorkSpace createWorkSpace(String[] lines) {
        String[] workspaceLimits = lines[0].trim().split("\\s+");

        return new WorkSpace(new Coordinates(
                Integer.parseInt(workspaceLimits[0]),
                Integer.parseInt(workspaceLimits[1])
        ));
    }

    private static Robot createNewRobot(String lines) {
        Pose initialPose = createInitialPose(lines);
        Navigator navigator = Navigator.createNew(initialPose);

        return new Robot(navigator);
    }

    private static Pose createInitialPose(String lines) {
        String[] posParts = lines.trim().split("\\s+");
        Coordinates coords = new Coordinates(
                Integer.parseInt(posParts[0]),
                Integer.parseInt(posParts[1])
        );
        Heading heading = Heading.fromCode(posParts[2].toUpperCase().charAt(0));

        return new Pose(coords, heading);
    }
}
