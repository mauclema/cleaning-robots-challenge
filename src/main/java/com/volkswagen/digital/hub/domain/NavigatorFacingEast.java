package com.volkswagen.digital.hub.domain;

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
    public String formattedLocation() {
        return String.format("%s %s", this.coordinates.toString(), "E");
    }

    @Override
    public Coordinates currentPosition() {
        return this.coordinates;
    }
}
