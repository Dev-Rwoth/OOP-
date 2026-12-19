# Qn.2 (a) — Written Answer (5 marks)

**Question:** Explain how inheritance enables code reuse and hierarchical
modelling in Object-Oriented Programming, specifying the exact roles of the
`extends`, `super` and `this` keywords during subclass instantiation and
method invocation.

---

## 1. Inheritance and code reuse

Inheritance establishes an **"is-a" relationship**: an `AgriTechYouth` *is a*
`YouthBeneficiary`. The common profile attributes `beneficiaryId`, `fullName`
and `district`, together with the base stipend rule, are declared **once** in
the parent and acquired automatically by all three subclasses.

Without inheritance, each of the three categories would re-declare the same
four members, producing **triplicated code**. A change to the common profile —
adding `dateOfBirth`, say — would then require three identical edits, with the
permanent risk that one is forgotten. With inheritance the change is made in
one place and propagates to every subclass on recompilation.

Reuse is **selective, not wholesale**: each subclass keeps what it inherits,
adds its own specialised state (`farmAcreage`, `githubRepos`, `toolkitCount`)
and overrides only the behaviour that genuinely differs.

## 2. Hierarchical modelling

The hierarchy mirrors the real administrative structure of the Youth Project:
one national beneficiary concept, three specialised categories. This yields
**polymorphic substitutability** — a single `ArrayList<YouthBeneficiary>` holds
all three types, and one payroll loop processes them:

```java
for (YouthBeneficiary b : register) {
    payroll += b.calculateStipend();   // dispatches to the actual subclass
}
```

No `if` chain and no `switch` are required, and a **fourth** beneficiary
category can be introduced without altering a single line of that loop. This is
the Open/Closed Principle, and it is what makes the hierarchy maintainable as
the project scales.

## 3. The exact role of `extends`

`extends` appears in the **class header** and does three things:

1. Declares the is-a relationship, making the subclass a **subtype**, so a
   subclass reference may be assigned wherever a parent reference is expected.
2. Causes the subclass to **inherit** all `public`, `protected` and
   package-private members of the parent. Private members still exist in the
   object but are not directly accessible.
3. Fixes the position in the hierarchy **at compile time**. Java permits only
   one direct superclass — single inheritance of implementation.

```java
public class AgriTechYouth extends YouthBeneficiary { ... }
```

## 4. The exact role of `super`

`super` has **two distinct uses**.

**(i) `super(...)` — constructor invocation during instantiation.**
It explicitly calls a parent constructor and **must be the first executable
statement** in the subclass constructor. The parent portion of the object must
be fully constructed before any subclass field is assigned, because subclass
code may depend on inherited state.

If `super(...)` is omitted, the compiler inserts an implicit no-argument
`super()`. If the parent declares no no-argument constructor, this is a
**compile-time error** — which is exactly why explicit chaining is required in
this scenario.

**(ii) `super.member` — access during method invocation.**
It reaches the parent's version of a field or method, bypassing the subclass's
own. This enables **reuse rather than duplication** in an override:

```java
@Override
public double calculateStipend() {
    return super.calculateStipend() + (farmAcreage * 12_000.0);
}
```

The base rule of UGX 80,000 is written once in the parent; the subclass extends
it rather than copying it.

## 5. The exact role of `this`

`this` is an implicit reference to **the object currently executing**. It also
has two uses.

**(i) `this.field` — disambiguation.** When a constructor parameter has the
same name as a field, the parameter **shadows** the field within that scope.
`this.` is the only way to reach the field:

```java
public YouthBeneficiary(String fullName) {
    this.fullName = fullName;    // this.field = parameter
}
```

Written as `fullName = fullName;` the statement assigns the parameter to
itself — a **silent no-op** that leaves the field `null`, with no compiler
error.

**(ii) `this(...)` — constructor delegation within the same class.** It calls
another constructor of that same class and, like `super(...)`, must be the
first statement. The two are therefore **mutually exclusive**: a constructor
may contain `this(...)` or `super(...)`, never both.

## 6. Verified order of execution

Running `PartA_Demo.java` for `new AgriTechYouth(...)` produces:

```
   [2] YouthBeneficiary(String,String,String) body starts
   [3] YouthBeneficiary fields initialised for Nakato Sarah
   [4] AgriTechYouth constructor body starts
   [5] AgriTechYouth subclass fields initialised
```

The full JVM sequence is:

1. `new AgriTechYouth(...)` allocates memory and default-initialises all fields.
2. `super(...)` transfers control upward to `YouthBeneficiary`.
3. `Object()` runs at the top of the chain.
4. The parent's **field initialisers** run, then its constructor **body**.
5. Control returns; the subclass's field initialisers run.
6. Finally the subclass constructor body executes.

**Construction proceeds top-down; the parent is always complete before the
child begins.**
