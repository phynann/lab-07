package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-05")
@Tag("R9")
@DisplayName("UC-05 Search catalogue")
class SearchCatalogueTest {

    @Test
    @DisplayName("main success scenario: search returns matching books")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a invalid query: System returns no results with helpful message")
    void ext2aInvalidQuery() { fail("not implemented"); }

    @Test
    @DisplayName("3a catalogue system unavailable: Search temporarily failing")
    void ext3aSystemUnavailable() { fail("not implemented"); }
}