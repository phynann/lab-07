# Campus Library System

## User-goal use cases

| Id | Name | Primary actor | Goal | Requirements covered |
|----|------|---------------|------|----------------------|
| UC-01 | Borrow book | Member | Borrow an available book. | R1, R4, R10 |
| UC-02 | Return book | Member | Return a borrowed book. | R2 |
| UC-03 | Reserve book | Member | Reserve a book that is not currently available. | R3 |
| UC-04 | Pay fine | Member | Pay an outstanding library fine. | R4, R5 |
| UC-05 | Search catalogue | Member | Find books in the library catalogue. | R9 |
| UC-06 | View account | Member | Review personal loan and fine information. | R9 |
| UC-07 | Manage catalogue | Librarian | Add or update catalogue information. | R6 |
| UC-08 | Extend loan | Librarian | Extend a member's loan. | R7 |
| UC-09 | Waive fine | Librarian | Waive a member's fine. | R7 |
| UC-10 | Send due-date reminders | Time (reminder trigger) | Initiate delivery of reminders for loans approaching their due date. | R8 |

`Visitor (anonymous)` also searches the catalogue in UC-05; it has no other use-case association. UC-01 and UC-06 use the University IdP, UC-04 uses CampusPay, and UC-03 and UC-10 request delivery through the Mail relay.

The full R1-R10 requirement statements were not included in the starter repository, so the coverage references and goal wording use the task brief's expected-output examples.
