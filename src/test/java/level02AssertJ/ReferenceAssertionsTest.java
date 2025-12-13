package level02AssertJ;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ReferenceAssertionsTest {

    @Test
    void objects_shouldBeSameReference() {
        Object ana = new Object();
        Object ari = ana;

        assertThat(ana).isSameAs(ari);
    }

    @Test
    void objects_shouldNotBeSameReference() {
        Object ana = new Object();
        Object ari = new Object();

        assertThat(ana).isNotSameAs(ari);
    }

}
