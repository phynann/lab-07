package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-08")
@Tag("R7")
@DisplayName("UC-08 Extend loan")
class ExtendLoanTest {

    @Test
    @DisplayName("main success scenario: loan extended and new due date shown")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a member not authenticated: System rejects the extend request")
    void ext2aMemberNotAuthenticated() { fail("not implemented"); }

    @Test
    @DisplayName("3a loan not found for member: System reports no active loan")
    void ext3aLoanNotFound() { fail("not implemented"); }

    @Test
    @DisplayName("4a maximum extensions exceeded: System refuses the extension")
    void ext4aMaxExtensionsExceeded() { fail("not implemented"); }
}