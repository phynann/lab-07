package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-07")
@Tag("R6")
@DisplayName("UC-07 Manage catalogue")
class ManageCatalogueTest {

    @Test
    @DisplayName("main success scenario: new book added to catalogue successfully")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a unauthorised access: Librarian denied without proper role")
    void ext2aUnauthorisedAccess() { fail("not implemented"); }

    @Test
    @DisplayName("3a title already exists: System reports the title is already in the catalogue")
    void ext3aTitleAlreadyExists() { fail("not implemented"); }
}