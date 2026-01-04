package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import com.volkswagen.digital.hub.domain.valueObject.Pose;

public class NavigatorFacingNorth implements Navigator {
   private final Coordinates coordinates;

    public NavigatorFacingNorth(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    @Override
    public Navigator spinLeft() {
        return new NavigatorFacingWest(this.coordinates);
    }

    @Override
    public Navigator spinRight() {
        return new NavigatorFacingEast(this.coordinates);
    }

    @Override
    public Navigator moveForward() {
        return new NavigatorFacingNorth(this.coordinates.increaseY());
    }

    @Override
    public Pose pose() {
        return new Pose(this.coordinates, Heading.NORTH);
    }

    @Override
    public Coordinates currentPosition() {
        return this.coordinates;
    }
}
