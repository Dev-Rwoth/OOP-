# Object-Oriented Programming — Qn.1

**YouthSkilz Uganda** — National Youth Digital Skilling & Micro-Grant Initiative

Cavendish University Uganda — Examinations, 2026

**Author:** Rwothomio Evans

---

## Scenario

Under the *Assignment for the Youth* National Youth Digital Skilling &
Micro-Grant Initiative, regional innovation hubs register unemployed youths
(storing `nationalId`, `fullName`, `age`, `district`, `skillTrack` and
`grantBalance`), assign them to mentor-led startup cohorts, track attendance,
and disburse seed-capital micro-grants via mobile money.

---

## Repository structure

| Part | Folder | Marks | Contents |
|---|---|---|---|
| (a) | [`Part_A_Class_vs_Object`](Part_A_Class_vs_Object) | 4 | Class vs Object; Instance vs Class (static) Variables |
| (b) | [`Part_B_UML_Class_Diagram`](Part_B_UML_Class_Diagram) | 5 | UML Class Diagram and its Java realisation |
| (c) | [`Part_C_Static_vs_Instance`](Part_C_Static_vs_Instance) | 5 | Static/instance defects: memory, compile and runtime failures |
| (d) | [`Part_D_OOAD_Evaluation`](Part_D_OOAD_Evaluation) | 6 | OOAD evaluation across 30 districts (discussion only) |

Each folder contains a `Part_X_Answer.md` write-up. Parts (a)–(c) also contain
runnable Java.

### Part A — `Part_A_Class_vs_Object`
| File | Role |
|---|---|
| `YouthParticipant.java` | The blueprint class, with instance and static sections labelled |
| `PartA_Demo.java` | Seven numbered demonstrations |
| `Part_A_Answer.md` | Written answer |

### Part B — `Part_B_UML_Class_Diagram`
| File | Role |
|---|---|
| `Participant.java` | Abstract superclass |
| `GrantEligible.java` | Interface — the grant contract |
| `YouthParticipant.java` | Core domain class #1 |
| `SkillingCohort.java` | Core domain class #2, aggregates 1..30 youths |
| `MentorParticipant.java` | Second subclass, proving polymorphic dispatch |
| `PartB_Demo.java` | Driver |
| `Part_B_Answer.md` | UML diagram and design justification |

### Part C — `Part_C_Static_vs_Instance`
| File | Role |
|---|---|
| `FaultyYouthParticipant.java.BROKEN` | The junior developer's code — **does not compile by design** |
| `BrokenFixAttempt.java.BROKEN` | The "obvious fix" that fails for the mirror reason |
| `MemoryCorruptionProof.java` | Runs the broken and correct designs side by side |
| `CorrectedYouthParticipant.java` | The repaired class |
| `PartC_Demo.java` | Driver |
| `Part_C_Answer.md` | Written analysis |

`.BROKEN` files are intentionally non-compiling and are excluded from the
build. Rename one to `.java` to reproduce its compiler error.

---

## Building and running

Requires a JDK (developed and verified on JDK 26).

Run everything at once, from the repository root:

```sh
sh RunAll.sh
```

Or run an individual part:

```sh
cd Part_A_Class_vs_Object   && javac *.java && java PartA_Demo
cd Part_B_UML_Class_Diagram && javac *.java && java PartB_Demo
cd Part_C_Static_vs_Instance && javac *.java && java PartC_Demo
cd Part_C_Static_vs_Instance && java MemoryCorruptionProof
```

---

## The four OOP pillars in this codebase

### Abstraction — hiding *how*, exposing *what*
- `Participant` is an **abstract class**: a generic participant cannot be
  instantiated, only a youth or a mentor.
- `GrantEligible` is an **interface**: a pure contract with no implementation.
- `calculateAttendanceRate()` hides a `boolean[60]` array and the percentage
  arithmetic behind one verb.
- `enrolParticipant()` hides the capacity, duplicate and skill-track checks.

### Encapsulation — the class defends its own data
- Every attribute is `private`.
- `grantBalance` changes only through `receiveGrant()` / `withdrawGrant()`,
  enforcing *no negative grants* and *never exceed UGX 2,000,000*.
- `listMembers()` returns a **defensive copy**, so no caller can inject a 31st
  youth into a cohort.
- Static counters are `private` with read-only getters, so no external code can
  fabricate a national total.

### Inheritance — reuse through "is-a"
- `YouthParticipant extends Participant`
- `MentorParticipant extends Participant`
- Shared state is declared **once** in the superclass; `super(...)` chains to
  the parent constructor and `super.toString()` reuses its formatting.

### Polymorphism — one call, many behaviours
- **Run-time (overriding):** `calculateStipend()` returns an attendance-banded
  amount for a youth but an experience-based fee for a mentor. A single loop
  over `ArrayList<Participant>` dispatches correctly with no `if` or `switch`.
- **Compile-time (overloading):** `receiveGrant(double)` versus
  `receiveGrant(double, int)`; `markAttendance(int, boolean)` versus
  `markAttendance(int, int, boolean)`.
- **Interface polymorphism:** `disburseGrants()` iterates over `GrantEligible`,
  never over `YouthParticipant`, so a new grant-eligible type requires **no
  change** to `SkillingCohort` (Open/Closed Principle).

---

## Key relationship

```
SkillingCohort  1  ◇────────────  1..30  YouthParticipant
```

**Aggregation**, not composition: a youth still exists in the national registry
after a cohort is dissolved.
