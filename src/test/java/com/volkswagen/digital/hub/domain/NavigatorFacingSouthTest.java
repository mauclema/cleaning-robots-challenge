package com.volkswagen.digital.hub.domain;

import com.volkswagen.digital.hub.domain.valueObject.Coordinates;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NavigatorFacingSouthTest {

    @Test
    void whenSpinLeft_shouldReturnNavigatorFacingEastWithSameCoordinates() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);
        Navigator navigator = new NavigatorFacingSouth(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.spinLeft();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingEast.class, newNavigator),
                () -> assertEquals(initialCoordinates, newNavigator.currentPosition())
        );
    }

    @Test
    void whenSpinRight_shouldReturnNavigatorFacingWestWithSameCoordinates() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 0);
        Navigator navigator = new NavigatorFacingSouth(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.spinRight();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingWest.class, newNavigator),
                () -> assertEquals(initialCoordinates, newNavigator.currentPosition())
        );
    }

    @Test
    void whenMoveForward_shouldReturnNewNavigatorFacingSouthWithYDecrementedValueByOne() {
        // GIVEN
        Coordinates initialCoordinates = new Coordinates(0, 1);
        Navigator navigator = new NavigatorFacingSouth(initialCoordinates);

        // WHEN
        Navigator newNavigator = navigator.moveForward();

        // THEN
        assertAll(
                () -> assertInstanceOf(NavigatorFacingSouth.class, newNavigator),
                () -> assertEquals(new Coordinates(0, 0), newNavigator.currentPosition())
        );
    }
}