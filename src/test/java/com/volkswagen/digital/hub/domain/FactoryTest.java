package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.exception.RobotCollisionException;
import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import com.volkswagen.digital.hub.domain.valueObject.Pose;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FactoryTest {

    @Test
    void whenCleanFloorIsCalled_shouldExecuteAllInstructionsForAllRobots() {
        // GIVEN
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));

        // Initial position: 1 2 N -> instructions: LMLMLMLMM
        Robot robotOne = new Robot(new NavigatorFacingNorth(new Coordinates(1, 2)));
        List<Instruction> instructionsRobotOne = List.of(
                Instruction.LEFT, Instruction.MOVE,
                Instruction.LEFT, Instruction.MOVE,
                Instruction.LEFT, Instruction.MOVE,
                Instruction.LEFT, Instruction.MOVE,
                Instruction.MOVE
        );

        // Initial position: 3 3 E -> instructions: MMRMMRMRRM
        Robot robotTwo = new Robot(new NavigatorFacingEast(new Coordinates(3, 3)));
        List<Instruction> instructionsRobotTwo = List.of(
                Instruction.MOVE, Instruction.MOVE,
                Instruction.RIGHT, Instruction.MOVE,
                Instruction.MOVE, Instruction.RIGHT,
                Instruction.MOVE, Instruction.RIGHT,
                Instruction.RIGHT, Instruction.MOVE
        );

        List<DeployedRobotInstructions> deployedRobostInstructions = List.of(
                new DeployedRobotInstructions(robotOne, instructionsRobotOne),
                new DeployedRobotInstructions(robotTwo, instructionsRobotTwo)
        );

        Factory factory = new Factory(workSpace, deployedRobostInstructions);

        // WHEN
        List<Pose> results = factory.cleanFloor();

        // THEN
        assertAll(
                () -> assertEquals(2, results.size(), "The number of results should match the number of deployed robots"),
                () -> assertEquals(new Coordinates(1, 3), results.getFirst().coordinates(), "Robot 1 should be at 1 3 coordinates"),
                () -> assertEquals(Heading.NORTH, results.getFirst().heading(), "Robot 1 should be facing North"),

                // Robot 2 Assertions
                () -> assertEquals(new Coordinates(5, 1), results.get(1).coordinates(), "Robot 2 should be at 5 1 coordinates"),
                () -> assertEquals(Heading.EAST, results.get(1).heading(), "Robot 2 should be facing East")
        );
    }

    @Test
    void whenRobotMovesToAParkedRobotPosition_shouldThrowException() {
        // GIVEN
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));

        // First robot completes its instructions and parks at (1, 1)
        Robot robotOne = new Robot(new NavigatorFacingNorth(new Coordinates(1, 0)));
        List<Instruction> instructionsRobotOne = List.of(Instruction.MOVE);

        // Second robot's path intersects with (1, 1)
        Robot robotTwo = new Robot(new NavigatorFacingEast(new Coordinates(0, 1)));
        List<Instruction> instructionsRobotTwo = List.of(
                Instruction.MOVE,Instruction.MOVE,
                Instruction.LEFT, Instruction.MOVE
        );

        List<DeployedRobotInstructions> deployment = List.of(
                new DeployedRobotInstructions(robotOne, instructionsRobotOne),
                new DeployedRobotInstructions(robotTwo, instructionsRobotTwo)
        );

        Factory factory = new Factory(workSpace, deployment);

        // WHEN & THEN
        assertThrows(RobotCollisionException.class, factory::cleanFloor);
    }
}