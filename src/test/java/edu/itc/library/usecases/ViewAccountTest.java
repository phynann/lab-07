package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-06")
@Tag("R9")
@DisplayName("UC-06 View account")
class ViewAccountTest {

    @Test
    @DisplayName("main success scenario: member loan and fine information displayed")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a account not found: System reports no account for the member")
    void ext2aAccountNotFound() { fail("not implemented"); }

    @Test
    @DisplayName("3a unauthenticated access: System rejects request without valid authentication")
    void ext3aUnauthenticatedAccess() { fail("not implemented"); }
}