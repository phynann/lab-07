USE CASE UC-04  Pay fine
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member
Goal in one sentence : A member pays an outstanding library fine.
Stakeholders  : Member - wants to clear their fine and restore borrowing privileges
                Library - wants fine revenue collected
                Director (offstage) - wants fine collection processed reliably
                CampusPay (supporting) - processes the payment transaction
Preconditions : 1. The Member is authenticated (UC-11).
                2. The Member has an outstanding fine.
Minimal guar. : If the payment fails at any step, the fine remains unpaid and the Member's borrowing status is unchanged.
Success guar. : The fine is recorded as paid, the Member's outstanding balance is reduced by the paid amount, and a confirmation is shown.
Trigger       : Member asks to pay an outstanding fine

Main success scenario
  1. Member asks to pay the outstanding fine
  2. System shows the outstanding fine amount
  3. System sends the payment request to CampusPay
  4. CampusPay confirms the payment
  5. System records the fine as paid and shows a confirmation

Extensions
  2a. No outstanding fine exists: System says so; the use case ends.
  3a. CampusPay is unreachable: The fine stays unpaid; Member is asked to retry later; use case fails.
  4a. CampusPay declines the payment: The fine stays unpaid; System shows the decline reason; use case fails.

Special requirements : Payment confirmation is displayed immediately after CampusPay confirms; all payment communication is encrypted.
Business rules       : R4 (fine calculation and blocking), R5 (fines paid through CampusPay)
Open issues          : None