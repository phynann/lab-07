package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-15")
@Tag("R12")
@Tag("R13")
@DisplayName("UC-15 Return partner item")
class ReturnPartnerItemTest {

    @Test
    @DisplayName("main success scenario: partner item returned and checked in")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a item not found: System reports no active partner item loan")
    void ext2aItemNotFound() { fail("not implemented"); }

    @Test
    @DisplayName("3a overdue partner item: Fine recorded and member notified")
    void ext3aOverduePartnerItem() { fail("not implemented"); }
}