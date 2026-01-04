package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import com.volkswagen.digital.hub.domain.valueObject.Pose;

public class NavigatorFacingSouth implements Navigator {
    private final Coordinates coordinates;

    public NavigatorFacingSouth(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    @Override
    public Navigator spinLeft() {
        return new NavigatorFacingEast(this.coordinates);
    }

    @Override
    public Navigator spinRight() {
        return new NavigatorFacingWest(this.coordinates);
    }

    @Override
    public Navigator moveForward() {
        return new NavigatorFacingSouth(this.coordinates.decreaseY());
    }

    @Override
    public Pose pose() {
        return new Pose(this.coordinates, Heading.SOUTH);
    }

    @Override
    public Coordinates currentPosition() {
        return this.coordinates;
    }
}
