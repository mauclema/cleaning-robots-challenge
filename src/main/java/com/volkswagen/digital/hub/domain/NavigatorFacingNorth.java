package com.volkswagen.digital.hub.domain;

public class NavigatorFacingNorth implements Navigator {
   private final Coordinates coordinates;

    public NavigatorFacingNorth(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    @Override
    public Navigator spinLeft() {
        return new NavigatorFacingWestern(this.coordinates);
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
    public String formattedLocation() {
        return String.format("%s %s", this.coordinates.toString(), "N");
    }

    @Override
    public Coordinates currentPosition() {
        return this.coordinates;
    }
}
