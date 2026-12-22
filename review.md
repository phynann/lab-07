# Review of library-draft.puml

Checklist numbers, as used in the lab's example table: (1) boundary named and drawn; (2) every use case is a goal; (3) actors are external roles; (4) relationships are correct, with no functional decomposition; (5) readable in ten seconds; (6) use cases have ids.

| # | Mistake | Rule broken | Concrete PlantUML fix |
|---|---------|-------------|------------------------|
| 1 | Database is an actor, drawn inside the boundary | (3) actors are external; storage is internal | delete `actor Database` |
| 2 | Kiosk is an actor | (3) a kiosk is a channel, not a role | delete `actor Kiosk` |
| 3 | Bob (head librarian) is an actor | (3) roles, not people | `actor Librarian` |
| 4 | Student and Staff are unrelated, and the only triangle points at Student on their link (says Staff is a Student) | (4) triangle points to the general actor | `Student --\|> Member` and `Staff --\|> Member` |
| 5 | Email Server is on the left | (3) supporting actors go on the right | `UC03 -- Mail`, so the actor follows the use case |
| 6 | No system boundary; dashed "Version 3" box instead | (1) name and draw the boundary | `rectangle "Campus Library System" { ... }` |
| 7 | Scan card, Click borrow, Update loan table, Send email, Print receipt are use cases | (2) these are steps, not goals | remove them; write them as scenario steps |
| 8 | "Library" is a use case | (2) it is the system, not a goal | use it only as the boundary name |
| 9 | Backup database is a use case | (2) a technical task with no user goal here | delete it; record as a non-functional requirement |
| 10 | Login includes every other use case | (4) include points from base to included | `UC01 ..> UC11 : <<include>>` |
| 11 | Borrow book to Scan card is «extend» | (4) a mandatory step is not an extension | remove; make it step 1 of Borrow book |
| 12 | Return book includes Pay fine | (4) a fine is conditional | `UC04 ..> UC02 : <<extend>>` |
| 13 | Includes chained to show execution order | (4) no functional decomposition | one `Pay fine` use case; show order in an activity diagram |
| 14 | Search is connected to nobody | (5) every use case needs an actor or a relationship | `Visitor -- UC05` and `Member -- UC05` |
| 15 | No use case ids | (6) use stable ids | `usecase "UC-01\nBorrow book" as UC01` |
| 16 | 14 ellipses and 21 arrows | (5) readable in ten seconds | keep goals only (see library-final.puml) |
