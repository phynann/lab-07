package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-10")
@Tag("R8")
@DisplayName("UC-10 Send due-date reminders")
class SendDueDateRemindersTest {

    @Test
    @DisplayName("main success scenario: reminders sent for loans approaching due date")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test
    @DisplayName("2a no eligible loans: No loans approaching due date; use case ends normally")
    void ext2aNoEligibleLoans() { fail("not implemented"); }
}