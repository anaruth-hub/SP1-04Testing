package level02AssertJ;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class MapaAssertionsTest {

    @Test
    void map_shouldContainKey() {
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Ana", 37);
        ages.put("Ruth", 27);

        assertThat(ages).containsKey("Ana");
    }
}
