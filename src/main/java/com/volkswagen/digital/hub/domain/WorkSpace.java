package com.volkswagen.digital.hub.domain;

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
            throw new IllegalArgumentException("Hazard: Robot fuera de los límites del WorkSpace");
        }
    }

    private void validateMoveWithOtherRobots(Coordinates coordinates) {
        if (parkedRobots.contains(coordinates)) {
            throw new IllegalStateException("Hazard: La posición ya está ocupada por otro robot");
        }
    }

    public void parkRobot(Coordinates coordinates) {
        validateMoveWithBoundaries(coordinates);
        this.parkedRobots.add(coordinates);
    }
}
