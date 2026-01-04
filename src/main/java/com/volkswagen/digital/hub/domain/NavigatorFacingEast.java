package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import com.volkswagen.digital.hub.domain.valueObject.Pose;

public class NavigatorFacingEast implements Navigator{
    private final Coordinates coordinates;

    public NavigatorFacingEast(Coordinates coordinates) {

        this.coordinates = coordinates;
    }

    @Override
    public Navigator spinLeft() {

        return new NavigatorFacingNorth(this.coordinates);
    }

    @Override
    public Navigator spinRight() {
        return new NavigatorFacingSouth(this.coordinates);
    }

    @Override
    public Navigator moveForward() {
        return new NavigatorFacingEast(this.coordinates.increaseX());
    }

    @Override
    public Pose pose() {
        return new Pose(this.coordinates, Heading.EAST);
    }

    @Override
    public Coordinates currentPosition() {
        return this.coordinates;
    }
}
