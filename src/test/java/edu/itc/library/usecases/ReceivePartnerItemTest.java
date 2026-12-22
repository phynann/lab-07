package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-14")
@Tag("R12")
@Tag("R13")
@DisplayName("UC-14 Receive partner item")
class ReceivePartnerItemTest {

    @Test
    @DisplayName("main success scenario: partner item received and checked in")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a item damaged: Librarian logs damage and notifies ILL Hub")
    void ext2aItemDamaged() { fail("not implemented"); }

    @Test
    @DisplayName("3a wrong item returned: System initiates return and notifies partner")
    void ext3aWrongItemReturned() { fail("not implemented"); }
}