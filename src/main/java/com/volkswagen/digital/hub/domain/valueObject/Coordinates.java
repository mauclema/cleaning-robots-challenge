package com.volkswagen.digital.hub.domain.valueObject;

import com.volkswagen.digital.hub.domain.exception.InvalidCoordinatesException;

public record Coordinates(
        int x,
        int y)
{
    public Coordinates {
        if (x < 0 || y < 0)
            throw new InvalidCoordinatesException("Negative values are not allowed");
    }

    public static Coordinates create(int x, int y) {
        return new Coordinates(x, y);
    }

    public Coordinates increaseX() {
        return new Coordinates(this.x + 1, this.y);
    }

    public Coordinates increaseY() {
        return new Coordinates(this.x, this.y + 1);
    }

    public Coordinates decreaseX() {
        if (this.x == 0) return this;
        return new Coordinates(this.x - 1, this.y);
    }

    public Coordinates decreaseY() {
        if (this.y == 0) return this;
        return new Coordinates(this.x, this.y - 1);
    }

    @Override
    public String toString() {
        return String.format("%d %d", this.x, this.y);
    }
}