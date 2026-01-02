package com.volkswagen.digital.hub.domain;

public interface Navigator {
    Navigator spinLeft();
    Navigator spinRight();
    Navigator moveForward();
    String formattedLocation();
    Coordinates currentPosition();
}
