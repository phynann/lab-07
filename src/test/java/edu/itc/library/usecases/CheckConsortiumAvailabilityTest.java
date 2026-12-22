package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-12")
@Tag("R11")
@Tag("R13")
@DisplayName("UC-12 Check consortium catalogue availability")
class CheckConsortiumAvailabilityTest {

    @Test
    @DisplayName("main success scenario: title availability checked in consortium")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("3a title not available in the consortium: Request forwarded to ILL Hub")
    void ext3aTitleNotAvailable() { fail("not implemented"); }

    @Test
    @DisplayName("5a ILL Hub unreachable: request queued for retry")
    void ext5aHubUnreachable() { fail("not implemented"); }
}