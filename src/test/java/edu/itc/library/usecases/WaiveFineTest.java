package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-09")
@Tag("R7")
@DisplayName("UC-09 Waive fine")
class WaiveFineTest {

    @Test
    @DisplayName("main success scenario: fine waived by librarian and recorded")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a member not authenticated: System rejects the waive request")
    void ext2aMemberNotAuthenticated() { fail("not implemented"); }

    @Test
    @DisplayName("3a fine record not found: System reports no fine to waive")
    void ext3aFineNotFound() { fail("not implemented"); }

    @Test
    @DisplayName("4a insufficient reason to waive: Librarian denied due to lack of justification")
    void ext4aInsufficientReason() { fail("not implemented"); }
}