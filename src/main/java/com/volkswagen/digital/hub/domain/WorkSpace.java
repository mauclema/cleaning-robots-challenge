package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.exception.RobotCollisionException;
import com.volkswagen.digital.hub.domain.exception.WorkSpaceLimitException;
import com.volkswagen.digital.hub.domain.valueObject.Coordinates;

import java.util.HashSet;
import java.util.Set;

public class WorkSpace {
    private final Coordinates coordinates;
    private Set<Coordinates> parkedRobots = new HashSet<>();

    public WorkSpace(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    public void validateMove(Coordinates coordinates) {
        validateMoveWithBoundaries(coordinates);
        validateMoveWithOtherRobots(coordinates);

    }

    private void validateMoveWithBoundaries(Coordinates coordinates) {
        if (coordinates.x() > this.coordinates.x() ||
                coordinates.y() > this.coordinates.y()) {
            throw new WorkSpaceLimitException("Move exceeds WorkSpace limits");
        }
    }

    private void validateMoveWithOtherRobots(Coordinates coordinates) {
        if (parkedRobots.contains(coordinates)) {
            throw new RobotCollisionException("Position unavailable due to existing robot");
        }
    }

    public void parkRobot(Coordinates coordinates) {
        validateMoveWithBoundaries(coordinates);
        this.parkedRobots.add(coordinates);
    }
}
