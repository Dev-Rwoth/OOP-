# Qn.1 (d) — Written Answer (6 marks)

**Question:** Evaluate how structured Object-Oriented Analysis and Design
(OOAD) using UML Use Case, Class and Sequence diagrams reduces project failure
compared to ad-hoc procedural coding when scaling the Youth Project across
30 districts.

> This part is a discussion question and requires no code submission.

---

## 1. Use Case diagrams — requirements failure eliminated at the cheapest stage

Ad-hoc procedural development begins with assumptions. A Use Case diagram
forces every actor and goal to be named and agreed *before* any code is
written:

- **Actors:** Hub Officer, Mentor, Youth, Mobile Money Gateway, Ministry Auditor
- **Use cases:** Register Youth, Assign to Cohort, Record Attendance,
  Disburse Micro-Grant, Generate District Report
- **Relationships:** `«include» Verify National ID`,
  `«extend» Flag Duplicate Registration`

Across 30 districts this matters disproportionately, because regional hubs
operate divergent informal practices. The diagram is a **language-neutral
contract** that a non-technical District Officer can read and validate.

Industry evidence consistently attributes the largest share of software project
failure to incomplete or changing requirements, and defects caught at the
requirements stage cost orders of magnitude less than those caught in
production. For a government grant programme, one omitted `Verify National ID`
use case equals duplicate youths drawing duplicate grants — financial loss and
audit failure.

## 2. Class diagrams — structural integrity, controlled change, parallel teams

Procedural code at this scale degenerates into global arrays and thousands of
interdependent functions. Adding a 31st district or a new skill track then
requires editing many scattered functions — classic **shotgun surgery**, where
every edit risks regression in unrelated modules.

The Class diagram supplies:

- **Encapsulation.** `grantBalance` is `private` and mutated only through
  `receiveGrant()` / `withdrawGrant()`, which guarantee "balance never
  negative" and "never exceed the ceiling". In procedural code any function can
  corrupt a global balance, and no single place can enforce the invariant.
- **Inheritance and polymorphism.** `Participant` as a superclass with
  `YouthParticipant`, `MentorParticipant` and `AlumniParticipant` subclasses,
  each overriding `calculateStipend()`. Procedural code needs a sprawling
  `switch` that must be located and edited everywhere a category is added. Here
  a new category is an **addition, not a modification** — the Open/Closed
  Principle.
- **Modular work allocation.** With interfaces fixed in the diagram, Team A
  builds `SkillingCohort` while Team B builds `MobileMoneyGateway`, and they
  integrate because the contract was agreed in advance. This is what makes a
  30-district rollout schedulable in parallel rather than serially.
- **Traceability.** Classes map directly to Java classes and to database
  tables, so drift between model and implementation becomes visible rather
  than hidden.

## 3. Sequence diagrams — behavioural and integration failures surfaced early

Grant disbursement is a multi-party, failure-prone transaction. A Sequence
diagram makes the message order and the failure branches explicit:

```
HubOfficer   → GrantService        : requestDisbursement(nationalId, amount)
GrantService → YouthParticipant    : isEligibleForGrant()
YouthParticipant → YouthParticipant: calculateAttendanceRate()
YouthParticipant --> GrantService  : true
GrantService → MobileMoneyGateway  : sendFunds(phone, amount)
MobileMoneyGateway --> GrantService: TransactionRef / TIMEOUT

   alt  success
        GrantService → YouthParticipant : updateBalance(amount)
        GrantService → AuditLog         : record(ref, officer, timestamp)
   else timeout
        GrantService → AuditLog         : recordFailure(...)
        GrantService --> HubOfficer     : retryAdvised
   end
```

Drawing this exposes, at design time and at zero cost, the questions that
ad-hoc coding discovers only in production with real public money: *What if the
gateway times out after debiting? Is the operation idempotent on retry? Who is
accountable in the audit trail?* The `alt` fragment is precisely where
**double-disbursement** — the most damaging failure mode for a micro-grant
scheme — is designed out.

## 4. Comparative evaluation

| Dimension | Ad-hoc procedural | Structured OOAD |
|---|---|---|
| Requirements | Implicit, discovered late | Explicit in Use Cases, validated early |
| Scaling to 30 districts | Complexity grows with every district; globals collide | A new district is new data/objects; structure is constant |
| Data integrity | Globals mutable from anywhere | Encapsulated; invariants enforced in one place |
| Cost of change | Shotgun surgery, high regression risk | Localised through inheritance and polymorphism |
| Team scaling | Serial work, frequent conflicts | Parallel work against agreed interfaces |
| Testing | Whole-program, end-to-end only | Unit-testable classes plus integration flows |
| Maintenance / handover | Tacit knowledge held by individuals | Diagrams serve as durable documentation |
| Audit and compliance | Trail retrofitted, often incomplete | Audit interactions modelled from the outset |

## 5. Honest limitation

OOAD is not free. It carries genuine up-front cost, risks **analysis
paralysis**, and its diagrams decay into fiction if not maintained alongside
the code. For a fifty-line throwaway utility, procedural coding is the correct
choice.

The justification here is specifically **scale and stakes**: 30 districts,
multiple stakeholder groups, public funds, an external payment gateway, a
decade-long maintenance horizon and statutory audit. At that scale the
modelling cost is repaid many times over.

## 6. Conclusion

Structured OOAD reduces project failure not by making coding easier, but by
**moving defect discovery earlier** — from expensive production failure (lost
grants, audit queries, loss of public trust) to inexpensive diagram correction
— while yielding an architecture whose complexity grows with the number of
*concepts* rather than the number of *districts*.
