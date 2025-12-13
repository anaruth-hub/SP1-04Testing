package level02AssertJ;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ExceptionAssertionsTest {

    @Test
    void shouldThrowArrayIndexOutOfBoundsException() {
        int[] numbers = {1, 2, 3};

        assertThatThrownBy(() -> {
            int value = numbers[10];
        }).isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }
}
