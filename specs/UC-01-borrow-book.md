USE CASE UC-01  Borrow book
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member
Goal in one sentence : A member borrows an available book copy using their university card.
Stakeholders  : Member - wants to borrow a book and read it
                Library - wants materials circulated responsibly and on time
                Director (offstage) - wants fine revenue collected and borrowing rules enforced
Preconditions : 1. The Member holds a valid university card.
                2. The Member's identity is established (the card is known to the system).
                3. The Member's card status is active (not blocked or expired).
                4. The Member has at most the maximum allowed number of active loans.
                5. The Member's outstanding fine is at or below the R4 limit of 10.00.
Minimal guar. : If the use case fails at any step, no loan record is created and the copy's status is unchanged.
Success guar. : A loan record exists for the copy with a due date 28 days from the loan date,
                the copy is marked ON_LOAN, and the Member is informed of the due date.
Trigger       : Member presents a copy and the university card at a terminal or kiosk

Main success scenario
  1. Member presents the university card at a terminal or kiosk
  2. System authenticates the Member (UC-11)
  3. Member presents the book copy
  4. System checks that the copy is available and not reserved for another member
  5. System checks the Member's outstanding fines against the R4 limit
  6. System records the loan and calculates the due date
  7. System marks the copy as ON_LOAN
  8. System confirms the loan and shows the due date

Extensions
  2a. IdP rejects the card (UC-11 authentication fails): System informs the Member that authentication failed; no loan is recorded; use case fails.
  3a. Outstanding fine above the R4 limit of 10.00: System refuses the loan with reason FINE_LIMIT; the copy remains AVAILABLE; use case fails.
  4a. The copy is reserved for another member (R3): System refuses the loan with reason RESERVED; the copy remains AVAILABLE; use case fails.

Special requirements : Response time at the kiosk is under 5 seconds; the kiosk is accessible per WCAG 2.1.
Business rules       : R3 (hold 3 days), R4 (0.50/day, block above 10.00)
Open issues          : None