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
├── Qn3/                              JDK/JRE/JVM, memory and debugging
│   ├── Part_A_JDK_JRE_JVM/
│   ├── Part_B_Stack_vs_Heap/
│   ├── Part_C_Broken_Program/
│   └── Part_D_TellerReceiptGenerator/
├── Qn5/                              Selection statements and operators
│   ├── Part_A_Selection_Statements/
│   ├── Part_B_Operator_Trace/
│   ├── Part_C_Kiosk_Validation_Bugs/
│   └── Part_D_SmartKioskCheckout/
│       ├── i_PackageMenu/            one roman numeral, one folder
│       ├── ii_StudentVerification/
│       ├── iii_NestedIfDiscount/
│       ├── iv_WalletDeduction/
│       └── Full_Integrated_Program/
├── README.md
└── RunAll.sh
```

**Every question part is an independent unit.** Each part folder is
self-contained, and inside a part each sub-requirement (each roman numeral, or
each construct under discussion) is its own separately compilable file with its
own `main` — nothing is bundled into one large program.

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

### Question 3 — Section B: Practical

| Part | Folder | Topic |
|---|---|---|
| (a) | `Qn3/Part_A_JDK_JRE_JVM` | JDK / JRE / JVM and the five execution phases |
| (b) | `Qn3/Part_B_Stack_vs_Heap` | Billing snippet with a Stack vs Heap diagram |
| (c) | `Qn3/Part_C_Broken_Program` | Three errors in the broken program, corrected |
| (d) | `Qn3/Part_D_TellerReceiptGenerator` | `TellerReceiptGenerator` with `Scanner` |

### Question 5 — 30 marks

Mobile-money and campus smart-canteen kiosk: USSD menu selections, dynamic
student loyalty discounts, wallet-balance validation and precision-safe tariff
arithmetic.

| Part | Folder | Marks | Topic | Independent units |
|---|---|---|---|---|
| (a) | `Qn5/Part_A_Selection_Statements` | 6 | `if`, `if...else`, nested `if`, the ladder, `switch`-case; why `break` and `default` matter | 6 files, one per construct |
| (b) | `Qn5/Part_B_Operator_Trace` | 7 | Hand-trace → `13 \| 4 \| 6 \| 6 \| 14 \| HOLD` | 2 files (verbatim + step-by-step) |
| (c) | `Qn5/Part_C_Kiosk_Validation_Bugs` | 7 | Three bugs in `checkPromo`: dead ladder rung, `==` on `String`, `=` instead of `>=` | 3 files (broken, fixed, proof) |
| (d) | `Qn5/Part_D_SmartKioskCheckout` | 10 | `SmartKioskCheckout` with `Scanner` | 4 files, one per roman numeral, plus the integrated program |

#### Qn.5 (d) — one file per roman numeral

Each roman numeral has **its own folder** containing its own single source
file, its own verified output transcript and its own README. No two units share
a directory and none reference each other.

| Roman numeral | Folder | File | Requirement |
|---|---|---|---|
| (i) | `i_PackageMenu/` | `Step_i_PackageMenu.java` | Menu + `switch`-case selector with a `default` exit |
| (ii) | `ii_StudentVerification/` | `Step_ii_StudentVerification.java` | `boolean` verification status + `double` wallet balance |
| (iii) | `iii_NestedIfDiscount/` | `Step_iii_NestedIfDiscount.java` | Nested `if`: 12% discount for a verified student on a package ≥ UGX 10,000 |
| (iv) | `iv_WalletDeduction/` | `Step_iv_WalletDeduction.java` | `if...else`: deduct the payable amount or warn of insufficient funds |
| — | `Full_Integrated_Program/` | `SmartKioskCheckout.java` | All four integrated, as the question requires |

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
cd Qn3/Part_A_JDK_JRE_JVM               && javac *.java && java PlatformInspector
cd Qn3/Part_B_Stack_vs_Heap             && javac *.java && java BillingSnippet
cd Qn3/Part_C_Broken_Program            && javac *.java && java TellerApp
cd Qn3/Part_D_TellerReceiptGenerator    && javac *.java && java TellerReceiptGenerator
```

Question 5 is deliberately granular — every unit runs on its own:

```sh
cd Qn5/Part_A_Selection_Statements  && javac *.java
java Demo_1_SimpleIf
java Demo_2_IfElse
java Demo_3_NestedIf
java Demo_4_IfElseIfLadder
java Demo_5_SwitchCase
java Demo_6_SwitchWithoutBreak

cd Qn5/Part_B_Operator_Trace        && javac *.java
java OperatorTrace
java StepByStepTrace

cd Qn5/Part_C_Kiosk_Validation_Bugs && javac *.java
java CheckPromoFixed
java BugProof_ReferenceVsEquals

cd Qn5/Part_D_SmartKioskCheckout
cd i_PackageMenu           && javac Step_i_PackageMenu.java          && java Step_i_PackageMenu
cd ii_StudentVerification  && javac Step_ii_StudentVerification.java && java Step_ii_StudentVerification
cd iii_NestedIfDiscount    && javac Step_iii_NestedIfDiscount.java   && java Step_iii_NestedIfDiscount
cd iv_WalletDeduction      && javac Step_iv_WalletDeduction.java     && java Step_iv_WalletDeduction
cd Full_Integrated_Program && javac SmartKioskCheckout.java          && java SmartKioskCheckout
```

### Intentionally broken files

Three folders carry `.BROKEN` files that **do not compile by design** — they
reproduce the faulty code exactly as each question presents it, so the real
`javac` message can be quoted rather than invented. The suffix keeps them out
of `javac *.java`; `RunAll.sh` copies each into a throw-away directory, compiles
it to capture the error, and deletes it again.

| File | Error it proves |
|---|---|
| `Qn1/Part_C_Static_vs_Instance/FaultyYouthParticipant.java.BROKEN` | non-static method called from a static context |
| `Qn1/Part_C_Static_vs_Instance/BrokenFixAttempt.java.BROKEN` | static method reading a non-static variable |
| `Qn3/Part_C_Broken_Program/tellerapp.java.BROKEN` | file name / public class mismatch; assignment to a `final` |
| `Qn5/Part_C_Kiosk_Validation_Bugs/CheckPromoBroken.java.BROKEN` | `bad operand types for binary operator '&&'` |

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

**Qn.5 (b)** — the hand-trace, confirmed by execution:

```
13 | 4 | 6 | 6 | 14 | HOLD
```

`a=13`, `b=4`, `c=6`, `res1=6`, `res2=14`, `status="HOLD"`. The transaction is
held because `12 / 5` is **integer** division yielding 2, not 2.4, so `res1` is
6 rather than greater than 10 — even though `b == 4` would have passed.

**Qn.5 (a)** — fall-through, measured:

```
--- BROKEN switch (no break, no default) ---
Customer chose 1 but is charged: UGX 25000

--- CORRECT switch (break + default) ---
Customer chose 1 and is charged: UGX 5000
```

**Qn.5 (c)** — `==` on a run-time `String`, measured:

```
runtimeTier == "GOLD"         -> false   <-- SAME TEXT, WRONG ANSWER
"GOLD".equals(runtimeTier)     -> true
```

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
