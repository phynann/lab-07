package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-16")
@Tag("R11")
@DisplayName("UC-16 Cancel inter-library loan")
class CancelInterLibraryLoanTest {

    @Test
    @DisplayName("main success scenario: active ILL request cancelled via ILL Hub")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a request already shipped: System refuses cancellation and informs member")
    void ext2aAlreadyShipped() { fail("not implemented"); }

    @Test
    @DisplayName("4a ILL Hub unreachable: cancellation queued for retry")
    void ext4aHubUnreachable() { fail("not implemented"); }
}
