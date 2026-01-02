package com.volkswagen.digital.hub.domain;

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
        return new NavigatorFacingWestern(this.coordinates);
    }

    @Override
    public Navigator moveForward() {
        return new NavigatorFacingSouth(this.coordinates.decreaseY());
    }

    @Override
    public String formattedLocation() {
        return String.format("%s %s", this.coordinates.toString(), "S");
    }

    @Override
    public Coordinates currentPosition() {
        return this.coordinates;
    }
}
