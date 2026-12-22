USE CASE UC-02  Return book
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member
Goal in one sentence : A member returns a borrowed book copy.
Stakeholders  : Member - wants to clear their loan record and restore borrowing eligibility
                Library - wants the copy back on the shelf for other members
                Director (offstage) - wants overdue fines assessed accurately
Preconditions : 1. The Member holds a valid university card.
                2. The Member's identity is established (UC-11 authentication has succeeded).
                3. The Member has an open loan for the copy being returned.
Minimal guar. : If the use case fails at any step, no change is made to the loan record or the copy status.
Success guar. : The loan is closed with a return date, the copy is marked AVAILABLE (or held for a waiting reservation per R3), and any overdue fine calculated under R4 is recorded.
Trigger       : Member presents a borrowed copy at a terminal or kiosk

Main success scenario
  1. Member presents the book copy at a terminal or kiosk
  2. System finds the open loan for the copy and the Member
  3. System records the return date
  4. System marks the copy as returned
  5. System checks the due date against the return date
  6. System checks for waiting reservations and makes the copy available or holds it

Extensions
  2a. No open loan is found for the Member and copy: System reports that no loan exists; no changes are made; use case fails.
  5a. The book is overdue (return date is after the due date, R4): System calculates and records a fine at 0.50 per overdue day; System offers the Member the option to pay now (UC-04 extends UC-02); main scenario continues at step 6.
  6a. The copy is reported damaged: System marks the copy as DAMAGED and removes it from circulation; the Member is informed; use case ends.

Special requirements : Response time at the kiosk is under 5 seconds; the kiosk is accessible per WCAG 2.1.
Business rules       : R3 (hold 3 days), R4 (0.50/day, block above 10.00)
Open issues          : None