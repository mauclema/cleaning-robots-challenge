package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import com.volkswagen.digital.hub.domain.valueObject.Pose;

public interface Navigator {
    Navigator spinLeft();
    Navigator spinRight();
    Navigator moveForward();
    Pose pose();
    Coordinates currentPosition();

    static Navigator createNew(Pose robotPose) {
        return switch (robotPose.heading()) {
            case NORTH -> new NavigatorFacingNorth(robotPose.coordinates());
            case EAST -> new NavigatorFacingEast(robotPose.coordinates());
            case SOUTH -> new NavigatorFacingSouth(robotPose.coordinates());
            case WEST -> new NavigatorFacingWest(robotPose.coordinates());
        };
    }
}
