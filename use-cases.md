# Scenarios for UC-01, UC-02 and UC-04

Written for Task 5 because the repository has no earlier scenario file. They give the extension ids used in traceability.md.

## UC-01 Borrow book (primary actor: Member)
Precondition: the Member is authenticated (UC-11).

1. Member presents a library card.
2. System validates the card.
3. System checks the Member's outstanding fines.
4. Member presents the book; System checks that the copy can be lent to this Member.
5. System records the loan and shows the due date.

- 2a. Card rejected: System explains why; no loan is recorded.
- 3a. Fine above the limit: System refuses the loan and shows the amount.
- 4a. Copy reserved by another member: System refuses the loan.

## UC-02 Return book (primary actor: Member)

1. Member presents the book.
2. System finds the open loan.
3. System records the return date.
4. System marks the copy as returned.
5. System checks the due date.
6. System checks for waiting reservations and makes the copy available.

- 2a. No open loan found: System reports it and changes nothing.
- 5a. Book is overdue: System records a fine. Member may pay it now (UC-04 extends UC-02).
- 6a. A reservation is waiting: System holds the copy and requests an e-mail through the Mail relay.

## UC-04 Pay fine (primary actor: Member)
Precondition: the Member is authenticated (UC-11).

1. Member asks to pay.
2. System shows the outstanding fine.
3. System sends the payment request to CampusPay.
4. CampusPay confirms the payment.
5. System records the fine as paid and shows a confirmation.

- 2a. No outstanding fine: System says so; the use case ends.
- 3a. CampusPay unavailable: the fine stays unpaid; Member is asked to retry later.
- 4a. Payment declined: the fine stays unpaid; System shows the reason.
