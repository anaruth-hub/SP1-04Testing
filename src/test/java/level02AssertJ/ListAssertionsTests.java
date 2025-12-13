package level02AssertJ;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ListAssertionsTests {

    record Someone(String name) {}

        @Test
        void list_shouldVerifyOrder_andAnyOrder_andUniqueness_andMissingElement() {
            Integer number = (7);
            String text = "hello";
            Someone someone = new Someone("Ruth");

            List<Object> list = new ArrayList<>();
            list.add(number);
            list.add(text);
            list.add(someone);

            assertThat(list).containsExactly(number, text, someone);

            assertThat(list).containsExactlyInAnyOrder(someone, number, text);

            Object notAdded = new Someone("Missing");
            assertThat(list).doesNotContain(notAdded);
        }
    }

