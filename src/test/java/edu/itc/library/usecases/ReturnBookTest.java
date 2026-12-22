package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tag.Group;
import org.junit.jupiter.api.Test;

@Tag("UC-02")
@Tag("R2")
@Tag("R4")
@DisplayName("UC-02 Return book")
class ReturnBookTest {

    @Test
    @DisplayName("main success scenario: book returned and due date cleared")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a no open loan found: System reports it and changes nothing")
    void ext2aLoanNotFound() { fail("not implemented"); }

    @Test
    @DisplayName("5a book is overdue: System records a fine")
    void ext5aBookOverdue() { fail("not implemented"); }

    @Test
    @DisplayName("6a a reservation is waiting: System holds the copy and requests e-mail")
    void ext6aReservationWaiting() { fail("not implemented"); }
}