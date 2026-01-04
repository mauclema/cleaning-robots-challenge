package com.volkswagen.digital.hub.domain.valueObject;

import com.volkswagen.digital.hub.domain.Heading;

public record Pose(
        Coordinates coordinates,
        Heading heading
) {
    public String formattedPose(){
        return String.format("%s %s", this.coordinates.toString(), heading.getCode());
    }
}
