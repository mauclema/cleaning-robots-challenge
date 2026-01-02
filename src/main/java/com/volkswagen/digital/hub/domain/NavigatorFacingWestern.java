package com.volkswagen.digital.hub.domain;

public class NavigatorFacingWestern implements Navigator {
    private final Coordinates coordinates;

    public NavigatorFacingWestern(Coordinates coordinates) {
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
        return new NavigatorFacingWestern(this.coordinates.decreaseX());
    }

    @Override
    public String formattedLocation() {
        return String.format("%s %s", this.coordinates.toString(), "W");
    }

    @Override
    public Coordinates currentPosition() {
        return this.coordinates;
    }
}
