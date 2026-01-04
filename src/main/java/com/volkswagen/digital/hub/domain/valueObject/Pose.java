package com.volkswagen.digital.hub.domain.valueObject;

import com.volkswagen.digital.hub.domain.Heading;

public record Pose(
        Coordinates coordinates,
        Heading heading
) {
    @Override
    public String toString(){
        return String.format("%s %s", this.coordinates.toString(), heading.getCode());
    }
}
