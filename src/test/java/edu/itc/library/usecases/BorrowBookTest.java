package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tag.Group;
import org.junit.jupiter.api.Test;

@Tag("UC-01")
@Tag("R1")
@Tag("R10")
@DisplayName("UC-01 Borrow book")
class BorrowBookTest {

    @Test
    @DisplayName("main success scenario: book borrowed and due date shown")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a card rejected: System explains why; no loan recorded")
    void ext2aCardRejected() { fail("not implemented"); }

    @Test
    @DisplayName("3a fine above the limit: System refuses the loan and shows the amount")
    void ext3aFineAboveLimit() { fail("not implemented"); }

    @Test
    @DisplayName("4a copy reserved by another member: System refuses the loan")
    void ext4aCopyReserved() { fail("not implemented"); }
}