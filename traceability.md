# Traceability matrix

The repository does not contain the full R1-R14 text. The wording below is inferred from actors.md and the lab examples. **Check it against the original requirements.**

| Req | Assumed statement |
|-----|-------------------|
| R1  | A member borrows an available book |
| R2  | A member returns a book |
| R3  | A member reserves an unavailable book and is told by e-mail when it is free |
| R4  | Overdue loans create fines; a high fine blocks borrowing |
| R5  | Fines are paid through CampusPay |
| R6  | A librarian maintains the catalogue |
| R7  | A librarian extends loans and waives fines |
| R8  | Members get due-date reminders by e-mail |
| R9  | Visitors and members search the catalogue; members view their account |
| R10 | University members are authenticated by the University IdP |
| R11 | Inter-library loan requests are mediated by the ILL Hub |
| R12 | Partner items are tracked upon receipt and return via the ILL Hub |
| R13 | Members can request titles not available in the consortium via the ILL Hub |
| R14 | Partner item overdue conditions are handled with fines and notifications |

## Matrix

| Req | UC01 | UC02 | UC03 | UC04 | UC05 | UC06 | UC07 | UC08 | UC09 | UC10 | UC11 | UC12 | UC13 | UC14 | UC15 | UC16 | Test class (JUnit 6) |
|-----|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|----------------------|
| R1  | x     |       |   |   |   |   |   |   |   |   | x |   |   |   |   |   | BorrowBookTest, AuthenticateTest |
| R2  |       | x     |   |   |   |   |   |   |   |   |   |   |   |   |   |   | ReturnBookTest |
| R3  | x(4a) | x(6a) | x |   |   |   |   |   |   |   |   |   |   |   |   |   | BorrowBookTest, ReturnBookTest, ReserveBookTest |
| R4  | x(3a) | x(5a) |   | x |   |   |   |   | x |   |   |   |   |   |   |   | BorrowBookTest, ReturnBookTest, PayFineTest, WaiveFineTest |
| R5  |       |       |   | x |   |   |   |   |   |   |   |   |   |   |   |   | PayFineTest |
| R6  |       |       |   |   |   |   | x |   |   |   |   |   |   |   |   |   | ManageCatalogueTest |
| R7  |       |       |   |   |   |   |   | x | x |   |   |   |   |   |   |   | ExtendLoanTest, WaiveFineTest |
| R8  |       |       |   |   |   |   |   |   |   | x |   |   |   |   |   |   | SendDueDateRemindersTest |
| R9  |       |       |   |   | x | x |   |   |   |   |   |   |   |   |   |   | SearchCatalogueTest, ViewAccountTest |
| R10 | x     |       |   |   |   |   |   |   |   |   | x |   |   |   |   |   | BorrowBookTest, AuthenticateTest |
| R11 |       |       |   |   |   |   |   |   |   |   |   | x |   |   |   |   | CheckConsortiumAvailabilityTest, RequestInterLibraryLoanTest |
| R12 |       |       |   |   |   |   |   |   |   |   |   |   |   | x |   |   | ReceivePartnerItemTest |
| R13 |       |       |   |   |   |   |   |   |   |   |   |   | x | x |   |   | CheckConsortiumAvailabilityTest, RequestInterLibraryLoanTest |
| R14 |       |       |   |   |   |   |   |   |   |   |   |   |   |   | x | x |   | ReturnPartnerItemTest, LendCopyToPartnerTest |

## Use case to test class

| Id | Use case | Test class |
|----|----------|------------|
| UC-01 | Borrow book | BorrowBookTest |
| UC-02 | Return book | ReturnBookTest |
| UC-03 | Reserve book | ReserveBookTest |
| UC-04 | Pay fine | PayFineTest |
| UC-05 | Search catalogue | SearchCatalogueTest |
| UC-06 | View account | ViewAccountTest |
| UC-07 | Manage catalogue | ManageCatalogueTest |
| UC-08 | Extend loan | ExtendLoanTest |
| UC-09 | Waive fine | WaiveFineTest |
| UC-10 | Send due-date reminders | SendDueDateRemindersTest |
| UC-11 | Authenticate | AuthenticateTest |
| UC-12 | Check consortium catalogue availability | CheckConsortiumAvailabilityTest |
| UC-13 | Request inter-library loan | RequestInterLibraryLoanTest |
| UC-14 | Receive partner item | ReceivePartnerItemTest |
| UC-15 | Return partner item | ReturnPartnerItemTest |
| UC-16 | Lend copy to partner | LendCopyToPartnerTest |

## Scenario methods

- **BorrowBookTest:** mainSuccessScenario, ext2aCardRejected, ext3aFineAboveLimit, ext4aCopyReserved
- **ReturnBookTest:** mainSuccessScenario, ext2aLoanNotFound, ext5aBookOverdue, ext6aReservationWaiting
- **PayFineTest:** mainSuccessScenario, ext2aNoOutstandingFine, ext3aPaymentServiceUnavailable, ext4aPaymentDeclined
- **ReserveBookTest:** mainSuccessScenario, ext2aMemberNotAuthenticated, ext3aTitleNotAvailableInConsortium, ext4aReservationCancelled
- **CheckConsortiumAvailabilityTest:** mainSuccessScenario, ext3aTitleNotAvailable, ext5aHubUnreachable
- **RequestInterLibraryLoanTest:** mainSuccessScenario, ext3aTitleNotAvailable, ext5aHubUnreachable
- **ReceivePartnerItemTest:** mainSuccessScenario, ext2aItemDamaged, ext3aWrongItemReturned
- **ReturnPartnerItemTest:** mainSuccessScenario, ext2aItemNotFound, ext3aOverduePartnerItem
- **LendCopyToPartnerTest:** mainSuccessScenario, ext2aNoAvailableCopy, ext3aPartnerUnreachable

## Findings

| Direction | Finding | Resolution |
|-----------|---------|------------|
| R -> UC | Every requirement R1-R14 has at least one use case | No use case added for a gap |
| R -> UC | No step sends an e-mail when a fine is issued; the assumed R8 covers due-date reminders only | Open question OQ-1: must members be e-mailed when a fine is issued? |
| R -> UC | R3 also needs a notification when a reserved book comes back | Added UC-02 extension 6a and the UC-02 to Mail relay association |
| R -> UC | R10 authentication was only shown as IdP links on UC-01 and UC-06 | Added UC-11 Authenticate, included by the use cases that need a signed-in user |
| UC -> R | UC-06 View account rests only on the assumed wording of R9 (possible gold plating) | Kept; open question OQ-2: does the product owner require an account view? |
| UC -> R | No other use case lacks a requirement | None removed |
| UC -> test | Every use case has a planned test class | No change |
| UC -> test | UC-10 depends on the current date | Inject a fixed java.time.Clock in SendDueDateRemindersTest |
| UC -> test | UC-04 and UC-11 depend on external systems | Use test doubles for CampusPay and the University IdP |
| UC -> test | New ILL use cases UC-12..UC-16 depend on ILL Hub external system | Use test doubles/mocks for ILL Hub in CheckConsortiumAvailabilityTest, RequestInterLibraryLoanTest, ReceivePartnerItemTest, ReturnPartnerItemTest, LendCopyToPartnerTest |