package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NavigatorFacingEastTest {

    @Test
    void whenSpinLeft_shouldReturnNavigatorFacingNorthWithSameCoordinates() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);
        Navigator navigator = new NavigatorFacingEast(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.spinLeft();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingNorth.class, newNavigator),
                () -> assertEquals(initialCoordinates, newNavigator.currentPosition())
        );
    }

    @Test
    void whenSpinRight_shouldReturnNavigatorFacingSouthWithSameCoordinates() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);
        Navigator navigator = new NavigatorFacingEast(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.spinRight();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingSouth.class, newNavigator),
                () -> assertEquals(initialCoordinates, newNavigator.currentPosition())
        );
    }

    @Test
    void whenMoveForward_shouldReturnNewNavigatorFacingEastWithXIncrementedValueByOne() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);
        Navigator navigator = new NavigatorFacingEast(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.moveForward();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingEast.class, newNavigator),
                () -> assertEquals(new Coordinates(1, 0), newNavigator.currentPosition())
        );
    }
}