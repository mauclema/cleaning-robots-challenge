package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.exception.RobotCollisionException;
import com.volkswagen.digital.hub.domain.exception.WorkSpaceLimitException;
import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WorkSpaceTest {

    @Test
    void whenCoordinatesAreWithinBoundaries_shouldNotThrowException() {
        // GIVEN
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));
        Coordinates validCoordinates = new Coordinates(3, 3);

        // WHEN & THEN
        assertDoesNotThrow(() -> workSpace.validateMove(validCoordinates));
    }

    @Test
    void whenCoordinatesAreAtTheBoundaries_shouldNotThrowException() {
        // GIVEN
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));
        Coordinates boundaryCoordinates = new Coordinates(5, 5);

        // WHEN & THEN
        assertDoesNotThrow(() -> workSpace.validateMove(boundaryCoordinates));
    }

    @Test
    void whenXCoordinateIsOutOfBounds_shouldThrowIllegalArgumentException() {
        // GIVEN
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));
        Coordinates outOfBoundsCoordinates = new Coordinates(6, 2);

        // WHEN & THEN
        assertThrows(
                WorkSpaceLimitException.class,
                () -> workSpace.validateMove(outOfBoundsCoordinates));
    }

    @Test
    void whenYCoordinateIsOutOfBounds_shouldThrowIllegalArgumentException() {
        // GIVEN
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));
        Coordinates outOfBoundsCoordinates = new Coordinates(2, 6);

        // WHEN & THEN
        assertThrows(
                WorkSpaceLimitException.class,
                () -> workSpace.validateMove(outOfBoundsCoordinates));
    }

    @Test
    void whenPositionIsOccupiedByAnotherRobot_shouldThrowIllegalStateException() {
        // GIVEN
        WorkSpace workSpace = new WorkSpace(new Coordinates(5, 5));
        Coordinates occupiedPosition = new Coordinates(2, 2);
        workSpace.parkRobot(occupiedPosition);

        // WHEN & THEN
        assertThrows(
                RobotCollisionException.class,
                () -> workSpace.validateMove(occupiedPosition));
    }

}