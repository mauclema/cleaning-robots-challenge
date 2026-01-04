package com.volkswagen.digital.hub.domain;

public record Pose(
        Coordinates coordinates,
        Heading heading
) {
    public String formattedPose(){
        return String.format("%s %s", this.coordinates.toString(), heading.getCode());
    }
}
