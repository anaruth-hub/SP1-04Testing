package level02AssertJ;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ArrayAssertionsTest {

    @Test
    void arrays_shouldBeIdentical() {
        int[] x = {1, 2, 3};
        int[] y = {1, 2, 3};

        assertThat(x).containsExactly(y);
    }
}
