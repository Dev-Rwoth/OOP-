# Object-Oriented Programming — Examination Answers

**YouthSkilz Uganda** — National Youth Digital Skilling & Micro-Grant Initiative
("Assignment for the Youth" project)

Cavendish University Uganda — Examinations, 2026

**Author:** Rwothomio Evans

---

## Scenario

Regional innovation hubs register unemployed youths (storing `nationalId`,
`fullName`, `age`, `district`, `skillTrack` and `grantBalance`), assign them to
mentor-led startup cohorts, track attendance, and disburse seed-capital
micro-grants via mobile money. The project supports three specialised
beneficiary categories: **AgriTechYouth**, **SoftwareDevYouth** and
**VocationalArtisanYouth**.

---

## Repository structure

```
.
├── Qn1/                              Registry, cohorts and static state
│   ├── Part_A_Class_vs_Object/
│   ├── Part_B_UML_Class_Diagram/
│   ├── Part_C_Static_vs_Instance/
│   └── Part_D_OOAD_Evaluation/
├── Qn2/                              Inheritance and composition
│   ├── Part_A_Inheritance_Keywords/
│   ├── Part_B_Hierarchy_Constructors/
│   ├── Part_C_Output_Trace/
│   └── Part_D_Composition_vs_Inheritance/
├── README.md
└── RunAll.sh
```

Every part folder contains a `Part_X_Answer.md` write-up. All parts except the
two discussion questions also contain runnable, verified Java.

### Question 1 — 20 marks

| Part | Folder | Marks | Topic |
|---|---|---|---|
| (a) | `Qn1/Part_A_Class_vs_Object` | 4 | Class vs Object; Instance vs Class (static) Variables |
| (b) | `Qn1/Part_B_UML_Class_Diagram` | 5 | UML Class Diagram: `YouthParticipant`, `SkillingCohort` |
| (c) | `Qn1/Part_C_Static_vs_Instance` | 5 | Static/instance defects: memory, compile and runtime failures |
| (d) | `Qn1/Part_D_OOAD_Evaluation` | 6 | OOAD across 30 districts *(discussion only)* |

### Question 2 — 20 marks

| Part | Folder | Marks | Topic |
|---|---|---|---|
| (a) | `Qn2/Part_A_Inheritance_Keywords` | 5 | Inheritance, code reuse, and `extends` / `super` / `this` |
| (b) | `Qn2/Part_B_Hierarchy_Constructors` | 5 | Hierarchy diagram, `super(...)` chaining, `this` disambiguation |
| (c) | `Qn2/Part_C_Output_Trace` | 5 | Output trace: field hiding vs method overriding |
| (d) | `Qn2/Part_D_Composition_vs_Inheritance` | 5 | Composition (has-a) over deep inheritance (is-a) |

---

## Building and running

Requires a JDK (developed and verified on JDK 26).

Run every code answer at once, from the repository root:

```sh
sh RunAll.sh
```

Or run an individual part:

```sh
cd Qn1/Part_A_Class_vs_Object           && javac *.java && java PartA_Demo
cd Qn1/Part_B_UML_Class_Diagram         && javac *.java && java PartB_Demo
cd Qn1/Part_C_Static_vs_Instance        && javac *.java && java PartC_Demo
cd Qn1/Part_C_Static_vs_Instance        && java MemoryCorruptionProof
cd Qn2/Part_A_Inheritance_Keywords      && javac *.java && java PartA_Demo
cd Qn2/Part_B_Hierarchy_Constructors    && javac *.java && java PartB_Demo
cd Qn2/Part_C_Output_Trace              && javac *.java && java Qn2C_Trace
cd Qn2/Part_D_Composition_vs_Inheritance && javac *.java && java PartD_Demo
```

### Intentionally broken files

`Qn1/Part_C_Static_vs_Instance` contains two `.BROKEN` files that **do not
compile by design** — they reproduce the junior developer's errors. They are
excluded from the build. Rename one to `.java` to see its compiler error.

---

## Key results

**Qn.1 (c)** — the two compiler errors, reproduced verbatim:

```
error: non-static method printProgramSummary() cannot be referenced
       from a static context
error: non-static variable totalRegisteredYouths cannot be referenced
       from a static context
```

The broken design reports `1, 1, 1` for three registered youths; the corrected
design reports `3, 3, 3`.

**Qn.2 (c)** — the snippet's exact output:

```
1:Base
2:Youth->Agripreneur
```

Demonstrating that construction runs parent-first and that duplicate field
names produce **hiding** (resolved at compile time by the reference's static
type), not overriding.

---

## The four OOP pillars across this codebase

### Abstraction — hiding *how*, exposing *what*
- `Participant` and `YouthBeneficiary` as **abstract classes**: a generic
  participant cannot be instantiated, only a concrete category.
- `GrantEligible` as an **interface**: a pure contract with no implementation.
- `calculateAttendanceRate()` hides a `boolean[60]` and the arithmetic.
- `enrolParticipant()` hides the capacity, duplicate and track checks.

### Encapsulation — the class defends its own data
- Every attribute is `private` or `protected`.
- `grantBalance` changes only through `receiveGrant()` / `withdrawGrant()`,
  enforcing *no negative grants* and *never exceed UGX 2,000,000*.
- `listMembers()` returns a **defensive copy**, so no caller can inject a 31st
  youth into a cohort.
- `MicroGrant` enforces approval and the no-overdraw rule regardless of caller.

### Inheritance — reuse through "is-a"
- `YouthParticipant` / `MentorParticipant` extend `Participant`.
- `AgriTechYouth`, `SoftwareDevYouth` and `VocationalArtisanYouth` extend
  `YouthBeneficiary`.
- `super(...)` chains to the parent constructor; `super.calculateStipend()`
  reuses the base rule rather than duplicating it.
- Hierarchies are deliberately kept **shallow** — two levels, never deep chains.

### Polymorphism — one call, many behaviours
- **Run-time (overriding):** `calculateStipend()` returns an attendance-banded
  amount for a youth but an experience-based fee for a mentor. One loop over
  `ArrayList<YouthBeneficiary>` dispatches correctly with no `if` or `switch`.
- **Compile-time (overloading):** `receiveGrant(double)` versus
  `receiveGrant(double, int)`; `markAttendance(int, boolean)` versus
  `markAttendance(int, int, boolean)`.
- **Interface polymorphism:** `disburseGrants()` iterates over `GrantEligible`,
  so a new grant-eligible type requires **no change** to `SkillingCohort`
  (Open/Closed Principle).

---

## Key relationships

```
SkillingCohort  1  ◇────────────  1..30  YouthParticipant     (aggregation)

                      YouthBeneficiary                         (generalisation)
                             △
         ┌───────────────────┼───────────────────┐
   AgriTechYouth    SoftwareDevYouth    VocationalArtisanYouth

YouthBeneficiary  ◆────  Mentor  +  MicroGrant                 (composition)
```
