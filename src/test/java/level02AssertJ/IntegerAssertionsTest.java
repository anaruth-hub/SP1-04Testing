package level02AssertJ;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class IntegerAssertionsTest {

    @Test
    void integers_shouldBeEqual() {
        Integer x = 10;
        Integer y = 10;

        assertThat(x).isEqualTo(y);

        }

    @Test
    void integers_shouldNotBeEqual() {
            Integer x = 10;
            Integer y = 20;

            assertThat(x).isNotEqualTo(y);


    }
}
