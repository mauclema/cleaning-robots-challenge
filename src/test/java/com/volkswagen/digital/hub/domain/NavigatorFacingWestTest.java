package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NavigatorFacingWestTest {

    @Test
    void whenSpinLeft_shouldReturnNavigatorFacingSouthWithSameCoordinates() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);
        Navigator navigator = new NavigatorFacingWest(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.spinLeft();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingSouth.class, newNavigator),
                () -> assertEquals(initialCoordinates, newNavigator.currentPosition())
        );
    }

    @Test
    void whenSpinRight_shouldReturnNavigatorFacingNorthWithSameCoordinates() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);
        Navigator navigator = new NavigatorFacingWest(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.spinRight();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingNorth.class, newNavigator),
                () -> assertEquals(initialCoordinates, newNavigator.currentPosition())
        );
    }

    @Test
    void whenMoveForward_shouldReturnNewNavigatorFacingWestWithXDecrementedValueByOne() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(1, 0);
        Navigator navigator = new NavigatorFacingWest(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.moveForward();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingWest.class, newNavigator),
                () -> assertEquals(new Coordinates(0, 0), newNavigator.currentPosition())
        );
    }
}