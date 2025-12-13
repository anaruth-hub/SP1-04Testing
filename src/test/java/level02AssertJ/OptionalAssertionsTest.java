package level02AssertJ;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class OptionalAssertionsTest {

    @Test
    void optional_shouldBeEmpty() {
        Optional<String> optional = Optional.empty();

        assertThat(optional).isEmpty();
    }
}
