# Qn.2 (c) — Written Answer (5 marks)

**Question:** Trace the exact console output and execution sequence of the
inheritance snippet, explaining why the compiler rejects or accepts each
statement.

---

## 1. The exact console output

The snippet as printed contains **no `main` method**, so by itself it produces
**no output at all**. Once an `AgriYouth` is instantiated — `new AgriYouth();`
— the output is exactly:

```
1:Base
2:Youth->Agripreneur
```

Two lines. Nothing else.

## 2. Does the compiler accept it?

**Yes — every statement compiles.** The question invites an answer of
"rejected", but there is no error. The reasons each line is legal:

| Statement | Verdict | Reason |
|---|---|---|
| `String role = "Youth";` in `Beneficiary` | **Accepted** | An ordinary field declaration |
| `String role = "Agripreneur";` in `AgriYouth` | **Accepted** | Legal **field hiding**. A subclass may declare a field of the same name as its parent's; it hides, it does not clash |
| `super.role` | **Accepted** | `role` has default (package-private) access and both classes are in the same package, so it is visible. `super.` explicitly selects the parent's hidden field |
| `this.role` | **Accepted** | Selects the subclass's own field |
| Implicit `super()` in `AgriYouth()` | **Accepted** | `Beneficiary` declares an accessible no-argument constructor, so the compiler-inserted `super()` resolves |

The one genuine error is the stray `|` character after the closing brace in
the printed paper (`}|`), which is a typesetting artefact, not part of the
code. As a token it would produce `error: illegal start of type`.

## 3. Execution sequence, step by step

| Step | Action | Output |
|---|---|---|
| 1 | `new AgriYouth()` — memory allocated, all fields set to defaults (`role = null` in **both** classes) | — |
| 2 | `AgriYouth()` has no explicit `super(...)`, so the compiler inserts an implicit `super()` as its first statement | — |
| 3 | Control passes to `Beneficiary()`, which first calls `Object()` | — |
| 4 | `Beneficiary`'s **field initialiser** runs: its `role` becomes `"Youth"` | — |
| 5 | `Beneficiary`'s **constructor body** runs | `1:Base` |
| 6 | Control returns to `AgriYouth`. **Only now** does its field initialiser run: its `role` becomes `"Agripreneur"` | — |
| 7 | `AgriYouth`'s constructor body evaluates `"2:" + super.role + "->" + this.role` | `2:Youth->Agripreneur` |

The governing rule: **field initialisers run immediately after the `super()`
call returns and immediately before the constructor body.** Construction
proceeds strictly top-down.

## 4. The key concept — field hiding, not overriding

This is the heart of the question.

**The object contains two separate `role` fields simultaneously.** They are not
merged, and the subclass's declaration does not replace the parent's — both
occupy distinct memory slots inside the one object. `super.role` reads the
parent's slot; `this.role` reads the subclass's. Hence `Youth->Agripreneur`
from a single object.

Critically, **fields are resolved at compile time by the static (declared)
type of the reference**, whereas **methods are resolved at run time by the
actual type of the object**. Field access is therefore not polymorphic:

```java
AgriYouth   a = new AgriYouth();
Beneficiary b = a;                 // SAME object, parent-typed reference

a.role    // "Agripreneur"   — static type AgriYouth
b.role    // "Youth"         — static type Beneficiary
```

Verified output confirming the asymmetry:

```
  a.role                 = Agripreneur
  ((Beneficiary) a).role = Youth

  s.label      (field,  static binding) = PARENT-field
  s.getLabel() (method, dynamic binding) = CHILD-method
```

**Fields are hidden; methods are overridden.** Only methods exhibit dynamic
dispatch.

## 5. A dangerous subtlety

Had `Beneficiary()` called an overridable method that reads `role`, the
subclass field would still be `null` at that moment, because step 6 has not yet
occurred. **Calling an overridable method from a constructor is therefore
unsafe** — the subclass is observed in a partially initialised state.

## 6. Conclusion

The snippet compiles and prints exactly two lines, `1:Base` then
`2:Youth->Agripreneur`. The output is explained by two rules: construction runs
**parent-first**, with field initialisers firing between `super()` and the
constructor body; and duplicate field names produce **hiding**, resolved
statically, rather than overriding, which applies only to methods.

In production code, hiding a field like this is a defect waiting to happen. The
correct design declares `role` **once** in the parent and lets each subclass
set it through the constructor, or exposes it through an overridden
`getRole()` method so that dynamic dispatch applies.
