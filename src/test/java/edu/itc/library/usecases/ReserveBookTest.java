package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-03")
@Tag("R3")
@DisplayName("UC-03 Reserve book")
class ReserveBookTest {

    @Test
    @DisplayName("main success scenario: book reserved and member notified when available")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a member not authenticated: System rejects the reserve request")
    void ext2aMemberNotAuthenticated() { fail("not implemented"); }

    @Test
    @DisplayName("3a title not available in the consortium: Request forwarded to ILL Hub")
    void ext3aTitleNotAvailableInConsortium() { fail("not implemented"); }

    @Test
    @DisplayName("4a reservation cancelled due to timeout: Member is notified")
    void ext4aReservationCancelled() { fail("not implemented"); }
}