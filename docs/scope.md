# Campus Library System - Scope Document
## Inter-library Loans Subsystem

### Purpose and Business Goals
The university joins a regional consortium of library partners. The ILL subsystem enables:
- **Request**: A member may request a title the campus library does not own; the partner library ships it via the ILL Hub.
- **Lend**: The campus library lends its own copies to partner libraries in return.
- **Receive/Return**: Partner items are received and returned through the ILL Hub, tracking status and overdue conditions.

Business goals: increase resource availability without purchasing every title, strengthen regional partnerships, and improve member satisfaction through broader access.

### Actors (7)
| Id | Actor | Kind | Primary / Supporting | Goals | From |
|----|-------|------|----------------------|-------|------|
| A1 | Member (Student, Staff) | person | primary | Borrow, return, reserve, request/cancel ILL, view account | R1-R5, R9-R11, R13 |
| A2 | Librarian | person | primary | Manage catalogue, receive/return partner items, extend loans, waive fines | R6-R7, R12, R14 |
| A3 | Visitor (anonymous) | person | primary | Search public catalogue | R9 |
| A4 | Partner library (via ILL Hub) | system | primary (UC-15) / supporting (UC-12..14, UC-16) | Request campus copies and fulfill/receive consortium ILL loans | R11-R14 |
| A5 | University IdP | system | supporting | Authenticate university members | R10, R11 |
| A6 | CampusPay | system | supporting | Process fine payments | R5, R14 |
| A7 | Mail relay | system | supporting | Deliver notification e-mails | R8, R11-R14 |

### In-Scope Use Cases (16)
| ID | Name | Primary Actor | One-line Goal | Priority |
|----|------|---------------|---------------|----------|
| UC-01 | Borrow book | Member | Borrow an available book from the catalogue | Must |
| UC-02 | Return book | Member | Return a borrowed book and update the system | Must |
| UC-03 | Reserve book | Member | Reserve a book that is not currently available | Must |
| UC-04 | Pay fine | Member | Pay an outstanding library fine via CampusPay | Must |
| UC-05 | Search catalogue | Member | Find books in the library catalogue | Must |
| UC-06 | View account | Member | Review personal loan and fine information | Must |
| UC-07 | Manage catalogue | Librarian | Add or update catalogue information | Must |
| UC-08 | Extend loan | Librarian | Extend a member's loan period | Must |
| UC-09 | Waive fine | Librarian | Waive a member's fine | Must |
| UC-10 | Send due-date reminders | Time (trigger) | Initiate delivery of reminders for loans approaching their due date | Must |
| UC-11 | Authenticate | Member via IdP | Authenticate a university member before system access | Must |
| UC-12 | Request inter-library loan | Member | Request a title not owned by the consortium from a partner library | Must |
| UC-13 | Receive partner item | Librarian | Receive a physical item from a partner library via the ILL Hub | Must |
| UC-14 | Return partner item | Librarian | Return a partner item to the originating library via the ILL Hub | Must |
| UC-15 | Lend copy to partner | Partner library | Lend a campus-owned copy to a partner library via the ILL Hub | Should |
| UC-16 | Cancel inter-library loan | Member | Cancel an active ILL request before it is fulfilled | Could |

### Out-of-Scope (7 items with reasons)
| Item | Reason |
|---|---|
| Consortium title acquisition | Acquiring new titles for the consortium collection is owned by procurement, not ILL operations |
| Direct member-to-member borrowing | Borrowing without ILL Hub mediation requires consortium policy not yet modelled |
| Rush / expedited shipping fees | Financial handling beyond the ILL Hub API contract |
| Digital / e-book consortium loans | Governed by separate DRM and licensing agreements |
| Facility or study room bookings | Unrelated to catalogue or inter-library loan exchange |
| Damaged partner item compensation | Handled by a separate administrative and financial process |
| Real-time consortium inventory sync | Each campus maintains an independent catalogue queried via ILL Hub on demand |

### Assumptions and Dependencies
- **IdP**: University Identity Provider is available and can authenticate members for all authenticated use cases (UC-01, UC-04, UC-12, UC-11). Failure to authenticate blocks loan requests and fine payments.
- **CampusPay**: External payment system processes fine payments for UC-04. CampusPay SLA of 2-second response time assumed; unavailability results in retry after 5 minutes (ext3a from UC-04 test).
- **ILL Hub**: Regional consortium API mediates all inter-library loan requests (UC-12, UC-13, UC-14, UC-15, UC-16). The Hub may be temporarily unavailable; requests are queued locally and retried with exponential back-off.

### Open Questions (with owners)
| ID | Question | Owner |
|----|----------|-------|
| OQ-1 | When a partner item is overdue, should the system automatically fine the Member (like UC-02 ext5a) or contact the Librarian first? | Librarian team lead |
| OQ-2 | What is the retry policy for ILL Hub unavailability — fixed attempts, exponential back-off, or operator intervention? | ILL Hub integration owner |
| OQ-3 | Should "Lend copy to partner" (UC-15) be a manual Librarian action or an automated API call through the ILL Hub? | Consortium policy owner |
| OQ-4 | Does the "Cancel inter-library loan" (UC-16) use case apply only before item shipment, or also after receipt but before the standard loan period ends? | ILL operations team |

---
*16 use cases (UC-01..UC-16), 7 actors, 7 out-of-scope items, 4 open questions with owners.*