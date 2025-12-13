package com.testing04.level01cExceptionsTest;

import com.testing04.level01cExceptions.ArrayOutOfBoundsThrower;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ArrayOutOfBoundsThrowerTest {

    @Test
    void triggerArrayIndexOutOfBounds_shouldThrowOutOfBoundsException() {
        ArrayOutOfBoundsThrower thrower = new ArrayOutOfBoundsThrower();

        assertThatThrownBy(thrower::triggerArrayIndexOutOfBounds)
                .isInstanceOf(ArrayIndexOutOfBoundsException.class);

    }
}
