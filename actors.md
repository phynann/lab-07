# Actors and boundary - Campus Library System

## Candidates

The starter repository did not include the full R1-R10 text. The candidates and requirement references below follow the R-numbered examples and scope supplied with the task.

| Noun from R1-R10 | Actor / inside / not an actor | Reason |
|------------------|-------------------------------|--------|
| Student | actor | A student uses library services as a Member. |
| Staff member | actor | A staff member uses library services as a Member. |
| Member | actor | A person seeking to borrow, return, reserve, pay fines, or view an account (R1-R5, R9, R10). |
| Librarian | actor | A person managing catalogue entries, extending loans, or waiving fines (R6-R7). |
| Anonymous visitor | actor | An unauthenticated person searches the public catalogue (R9). |
| University IdP | actor | An external system authenticates university members (R1, R10). |
| CampusPay | actor | An external system processes fine payments (R5). |
| Mail relay | actor | An external system delivers notification e-mails (R3, R8). |
| Time / reminder trigger | actor | An external scheduled trigger initiates due-date reminders (R8); it is modeled as a supporting system actor. |
| Book | inside | A catalogue item managed by the Campus Library System, not an external role. |
| Loan | inside | Library loan information and rules are part of the system. |
| Fine | inside | Fine records and calculations are part of the system; payment processing is external. |
| Reservation | inside | Reservation records and rules are part of the system. |
| Catalogue | inside | Catalogue data and management are part of the system. |
| Notifications logic | inside | The system decides when and what to notify; the Mail relay only delivers e-mail. |
| Database | inside | A storage implementation detail, not an external participant. |
| Self-service kiosk | not an actor | A user interface/channel through which a Member may use the system, not a role or separate external system. |
| Library director | not an actor | A stakeholder who may have an interest in outcomes but does not directly interact in the stated requirements. |
| Refund | not an actor | A payment outcome/process, not a person or external system; refunds belong to CampusPay. |

## Actors

| Id | Actor | Kind (person/system) | Primary / supporting | Goals or service | From |
|----|-------|----------------------|----------------------|------------------|------|
| A1 | Member (Student, Staff) | person | primary | Borrow and return books, reserve books, pay fines, search the catalogue, view an account | R1-R5, R9-R10 |
| A2 | Librarian | person | primary | Manage the catalogue, extend loans, waive fines | R6-R7 |
| A3 | Visitor (anonymous) | person | primary | Search the public catalogue without signing in | R9 |
| A4 | University IdP | system | supporting | Authenticate university members | R1, R10 |
| A5 | CampusPay | system | supporting | Process fine payments | R5 |
| A6 | Mail relay | system | supporting | Deliver notification e-mails | R3, R8 |
| A7 | Time (reminder trigger) | system | supporting | Trigger scheduled due-date reminder processing | R8 |

## Boundary: "Campus Library System"

Inside the boundary:

- Loans and loan rules
- Reservations and reservation rules
- Fine records and fine calculations
- Catalogue data and catalogue management
- Account-view logic
- Notification content and scheduling logic

Outside the boundary:

1. Managing University IdP accounts and credentials: owned by the university identity service.
2. Processing fine-payment transactions and refunds: owned by CampusPay.
3. Selecting, purchasing, and acquiring new titles: a procurement process, not a library-system function in these requirements.
4. Delivering e-mail: performed by the external Mail relay; the library system only prepares and requests notifications.
5. Kiosk hardware and its user interface: an access channel, not part of the modeled library-service boundary.

The self-service kiosk is not an actor because it does not have an independent goal; the Member remains the actor whether using a kiosk or another interface. Time is treated as an actor in the context model because the R8 scheduled trigger is external to the system and initiates reminder processing; it is a supporting system actor, not a human primary actor. The anonymous Visitor is an actor because they directly request catalogue search (R9), even though they do not authenticate; they have exactly one association in the use-case diagram.
