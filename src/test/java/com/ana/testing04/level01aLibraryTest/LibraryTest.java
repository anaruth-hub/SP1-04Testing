package com.ana.testing04.level01aLibraryTest;

import com.ana.testing04.level01aLibrary.Library;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LibraryTest {

    private Library mylibrary;

    @BeforeEach
    void initialized() {
        mylibrary = new Library();
    }

    @Test
    void collectionShouldNotBeNullAfterInstantiation() {
        assertThat(mylibrary.getBooks())
                .isNotNull()
                .isEmpty();
    }

    @Test
    void collectionSizeShouldBeCorrectAfterAddigBooks() {
        mylibrary.addBook("Ontology of language");
        mylibrary.addBook("The Bible of Natural Bodybuilding");
        mylibrary.addBook("The 7 Habits of Highly Productive People");

        assertThat(mylibrary.getBooks()).hasSize(3);
    }

    @Test
    void booksShouldBeInInsertionOrder() {
        mylibrary.addBook("Ontology of language");
        mylibrary.addBook("The Bible of Natural Bodybuilding");
        mylibrary.addBook("The 7 Habits of Highly Productive People");

        assertThat(mylibrary.getBooks())
                .containsExactly("Ontology of language", "The Bible of Natural Bodybuilding", "The 7 Habits of Highly Productive People");
    }

    @Test
    void getBookAtShouldReturnCorrectTitle() {
        mylibrary.addBook("Ontology of language");
        mylibrary.addBook("The Bible of Natural Bodybuilding");


        assertThat(mylibrary.getBookAt(1)).isEqualTo("The Bible of Natural Bodybuilding");
    }

    @Test
    void addBooksAtShouldInsertBookAtSpecificPosition() {
        mylibrary.addBook("Ontology of language");
        mylibrary.addBook("The 7 Habits of Highly Productive People");

        mylibrary.addBook("The Bible of Natural Bodybuilding", 1);

        assertThat(mylibrary.getBooks())
                .containsExactly("Ontology of language", "The Bible of Natural Bodybuilding", "The 7 Habits of Highly Productive People");
    }

    @Test
    void removeBookShouldReduceCollectionSize() {
        mylibrary.addBook("Ontology of language");
        mylibrary.addBook("The Bible of Natural Bodybuilding");

        boolean removed = mylibrary.removeBook("Ontology of language");

        assertThat(removed).isTrue();
        assertThat(mylibrary.getBooks())
                .containsExactly("The Bible of Natural Bodybuilding");
    }

    @Test
    void getBooksStructuredShouldReturnAlphabeticallyStructuredListWithoutModifyingOriginal() {
        mylibrary.addBook("The 7 Habits of Highly Productive People");
        mylibrary.addBook("Ontology of language");
        mylibrary.addBook("The Bible of Natural Bodybuilding");

        List<String> structured = mylibrary.getBooksStructured();

        assertThat(structured)
                .containsExactly("Ontology of language", "The 7 Habits of Highly Productive People", "The Bible of Natural Bodybuilding");

        assertThat(mylibrary.getBooks())
                .containsExactly("The 7 Habits of Highly Productive People", "Ontology of language", "The Bible of Natural Bodybuilding");

    }

    @Test
    void shouldNotAllowDuplicatedTitles() {
        mylibrary.addBook("Ontology of language");

        assertThatThrownBy(() -> mylibrary.addBook("Ontology of language"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("The book already exists: Ontology of language");
    }

    @Test
    void shouldNotAllowNullOrBlankTitles() {
        assertThatThrownBy(() -> mylibrary.addBook(null))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> mylibrary.addBook(" "))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
