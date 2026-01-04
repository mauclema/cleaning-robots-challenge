package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import com.volkswagen.digital.hub.domain.valueObject.Pose;

public class NavigatorFacingWest implements Navigator {
    private final Coordinates coordinates;

    public NavigatorFacingWest(Coordinates coordinates) {
        this.coordinates = coordinates;
    }


    @Override
    public Navigator spinLeft() {
        return new NavigatorFacingSouth(this.coordinates);
    }

    @Override
    public Navigator spinRight() {
        return new NavigatorFacingNorth(this.coordinates);
    }

    @Override
    public Navigator moveForward() {
        return new NavigatorFacingWest(this.coordinates.decreaseX());
    }

    @Override
    public Pose pose() {
        return new Pose(this.coordinates, Heading.WEST);
    }

    @Override
    public Coordinates currentPosition() {
        return this.coordinates;
    }
}
