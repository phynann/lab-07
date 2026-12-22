package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-04")
@Tag("R5")
@Tag("R4")
@DisplayName("UC-04 Pay fine")
class PayFineTest {

    @Test
    @DisplayName("main success scenario: fine paid via CampusPay and recorded")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a no outstanding fine: System says so and the use case ends")
    void ext2aNoOutstandingFine() { fail("not implemented"); }

    @Test
    @DisplayName("3a CampusPay unavailable: fine stays unpaid; Member asked to retry later")
    void ext3aPaymentServiceUnavailable() { fail("not implemented"); }

    @Test
    @DisplayName("4a payment declined: fine stays unpaid; System shows the reason")
    void ext4aPaymentDeclined() { fail("not implemented"); }
}