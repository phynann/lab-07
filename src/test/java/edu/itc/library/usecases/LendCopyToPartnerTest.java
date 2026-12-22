package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-16")
@Tag("R14")
@Tag("R13")
@DisplayName("UC-16 Lend copy to partner")
class LendCopyToPartnerTest {

    @Test
    @DisplayName("main success scenario: copy lent to partner library via ILL Hub")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a no available copy: System reports no copy available for lending to partner")
    void ext2aNoAvailableCopy() { fail("not implemented"); }

    @Test
    @DisplayName("3a partner unreachable: ILL Hub cannot contact partner library")
    void ext3aPartnerUnreachable() { fail("not implemented"); }
}