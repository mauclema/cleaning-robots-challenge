package com.volkswagen.digital.hub.domain.valueObject;

import com.volkswagen.digital.hub.domain.exception.InvalidCoordinatesException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordinatesTest {
    @Test
    void whenXCooordinateValueIsNegative_shouldThrowException() {
        // GIVEN
        int x = -1;
        int y = 5;

        // WHEN & THEN
        assertThrows(
                InvalidCoordinatesException.class,
                () -> new Coordinates(x, y)
        );

    }

    @Test
    void whenYCooordinateValueIsNegative_shouldThrowException() {
        // GIVEN
        int x = 1;
        int y = -5;

        // WHEN & THEN
        assertThrows(
                InvalidCoordinatesException.class,
                () -> new Coordinates(x, y)
        );

    }

    @Test
    void whenIncreaseX_shouldReturnNewCoordinatesWithXIncrementedValueByOne() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);

        // WHEN
        Coordinates newCoordinate = initialCoordinates.increaseX();

        // THEN
        assertAll(
                () -> assertEquals(new Coordinates(1,0), newCoordinate)
        );
    }

    @Test
    void whenIncreaseY_shouldReturnNewCoordinatesWithYIncrementedValueByOne() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);

        // WHEN
        Coordinates newCoordinate = initialCoordinates.increaseY();

        // THEN
        assertAll(
                () -> assertEquals(new Coordinates(0,1), newCoordinate)
        );
    }

    @Test
    void whenDecreaseX_shouldReturnNewCoordinatesWithXDecrementedValueByOne() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(1, 1);

        // WHEN
        Coordinates newCoordinate = initialCoordinates.decreaseX();

        // THEN
        assertAll(
                () -> assertEquals(new Coordinates(0,1), newCoordinate)
        );
    }

    @Test
    void whenDecreaseY_shouldReturnNewCoordinatesWithYDecrementedValueByOne() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(1, 1);

        // WHEN
        Coordinates newCoordinate = initialCoordinates.decreaseY();

        // THEN
        assertAll(
                () -> assertEquals(new Coordinates(1,0), newCoordinate)
        );
    }

    @Test
    void whenDecreaseYAtZero_shouldReturnSamePosition() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(1, 0);

        // WHEN
        Coordinates newCoordinate = initialCoordinates.decreaseY();

        // THEN
        assertAll(
                () -> assertEquals(initialCoordinates, newCoordinate)
        );
    }

    @Test
    void whenDecreaseXAtZero_shouldReturnSamePosition() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 1);

        // WHEN
        Coordinates newCoordinate = initialCoordinates.decreaseX();

        // THEN
        assertAll(
                () -> assertEquals(initialCoordinates, newCoordinate)
        );
    }

}