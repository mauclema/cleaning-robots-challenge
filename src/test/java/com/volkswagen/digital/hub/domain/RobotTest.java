package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RobotTest {

    @Test
    void whenRunInstructionIsLeft_shouldUpdateNavigatorToFaceWest() {
        // GIVEN
        Navigator initialNavigator = new NavigatorFacingNorth(new Coordinates(0, 0));
        Robot robot = new Robot(initialNavigator);
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));

        // WHEN
        robot.runInstruction(Instruction.LEFT, workSpace);

        // THEN
        assertAll(
                () -> assertEquals(Heading.WEST, robot.pose().heading())
        );
    }

    @Test
    void whenRunInstructionIsRight_shouldUpdateNavigatorToFaceEast() {
        // GIVEN
        Navigator initialNavigator = new NavigatorFacingNorth(new Coordinates(0, 0));
        Robot robot = new Robot(initialNavigator);
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));

        // WHEN
        robot.runInstruction(Instruction.RIGHT, workSpace);

        // THEN
        assertAll(
                () -> assertEquals(Heading.EAST, robot.pose().heading())
        );
    }

    @Test
    void whenRunInstructionMove_shouldUpdatePositionCorrectlty() {
        // GIVEN
        Navigator initialNavigator = new NavigatorFacingNorth(new Coordinates(0, 0));
        Robot robot = new Robot(initialNavigator);
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));

        // WHEN
        robot.runInstruction(Instruction.MOVE, workSpace);

        // THEN
        assertAll(
                () -> assertEquals(new Coordinates(0, 1), robot.pose().coordinates()),
                () -> assertEquals(Heading.NORTH, robot.pose().heading())
        );
    }

    @Test
    void whenMoveIsNotValid_shouldNotUpdateRobotNavigator() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(1, 1);
        Robot robot = new Robot(new NavigatorFacingNorth(initialCoordinates));
        // Configuramos un WorkSpace que forzará una invalidación por límites
        WorkSpace restrictedWorkSpace = new WorkSpace(new Coordinates(1, 1));

        // WHEN & THEN
        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> robot.runInstruction(Instruction.MOVE, restrictedWorkSpace)),
                () -> assertEquals(initialCoordinates, robot.pose().coordinates())
        );
    }
}