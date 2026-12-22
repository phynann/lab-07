# Campus Library System

- **Author:** kriyaMustafa (`phynann`)
- **Tool:** PlantUML (JDK 25, Smetana layout) + JUnit / Maven Wrapper
- **How to render & verify:**
  ```bash
  java -jar tools/plantuml.jar -checkonly diagrams/*.puml
  java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/*.puml
  ./mvnw -q test -Dgroups=UC-01
  ```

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

## Relationship justification (`diagrams/library-v2.puml`)

Refactored `library-v1` into `library-v2`: extracted `UC-11 Authenticate` (`«include»`), attached `UC-04 Pay fine` to `UC-02 Return book` (`«extend»`), introduced actor generalization (`Student --|> Member`, `Staff --|> Member`) with `UC-12 Request purchase` on `Staff` only, and evaluated use-case generalization for R5.

| Relationship | From -> To | Reason | Alternative considered |
|---|---|---|---|
| `«include»` | `UC-01`, `UC-02`, `UC-03`, `UC-04`, `UC-06` -> `UC-11 Authenticate` | R10: member identity is required every time for borrowing, returning, reserving, paying fines, and viewing the account, with the same authentication steps; `UC-11` isolates the single `University IdP` association. `UC-05 Search catalogue` is excluded because anonymous visitors can search without signing in. | Copy authentication steps into all 5 use-case specifications and keep `IdP` associations duplicated on each use case. |
| `«extend»` | `UC-04 Pay fine` -> `UC-02 Return book` `[fine outstanding]` | R4: paying a fine during a return is optional and occurs only at the `fine outstanding` extension point when a book is returned late; `UC-02` remains unaware of payment details, and `UC-04` stays directly reachable by `Member`. | `«include»` from `UC-02` to `UC-04` (wrong: not every return has an outstanding fine). |
| Generalization (actor) | `Student`, `Staff` `--|>` `Member` | Both `Student` and `Staff` share all `Member` goals (`UC-01`..`UC-06`), while `Staff` adds the specialized `UC-12 Request purchase` goal. | Two unrelated actors with 6 duplicated associations each (13 lines instead of 9). |
| REJECTED gen. (use case) | `Pay online` / `Pay at desk` `--|>` `Pay fine` | R5: both ways of paying share the same goal and almost all steps, differing only in step 4 (CampusPay online vs. cash recorded at the desk); not enough structural difference to warrant separate child use cases. | Model two specialized child use cases; kept instead as alternative flows / extensions `4a`/`4b` inside `UC-04` spec. |

Counts in `diagrams/library-v2.puml`: **associations 16 · include 5 · extend 1 · generalization 2** (associations outnumber includes + extends: 16 > 6).

## Diagram checklist (`diagrams/library-final.puml`)

- [x] **1. System boundary:** Named `Campus Library System` and encloses all use cases; external systems sit outside.
- [x] **2. Goal-level use cases:** Every use case is a user goal named `verb + object` (no UI steps or internal computations).
- [x] **3. Actors:** External roles only (no personal names, database, or kiosk); primary actors on the left, supporting actors on the right.
- [x] **4. Relationships:** Correct arrow directions (`base ..> included : <<include>>`, `extension ..> base : <<extend>>`, `child --|> parent`); no functional decomposition chains.
- [x] **5. Readability:** 11 use cases in the final core diagram, clean layout, readable in ten seconds.
- [x] **6. Identifiers & verification:** Stable `UC-nn` IDs on every use case; all `.puml` sources pass `-checkonly` and have `.png` exports.
