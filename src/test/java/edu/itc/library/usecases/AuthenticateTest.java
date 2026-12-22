package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-11")
@Tag("R10")
@DisplayName("UC-11 Authenticate")
class AuthenticateTest {

    @Test
    @DisplayName("main success scenario: member authenticated via University IdP")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a IdP unavailable: Authentication service temporarily down")
    void ext2aIdPUnavailable() { fail("not implemented"); }

    @Test
    @DisplayName("3a invalid credentials: Authentication failed with error message")
    void ext3aInvalidCredentials() { fail("not implemented"); }
}