# Qn.2 (d) — Written Answer (5 marks)

**Question:** Justify why a software architect for the Youth Project should
favour Composition (has-a, such as `YouthBeneficiary` containing `Mentor` and
`MicroGrant` objects) over deep multi-level Inheritance (is-a), to avoid
fragile base-class coupling and rigid class hierarchies.

---

## 1. The distinction

| | **Inheritance (is-a)** | **Composition (has-a)** |
|---|---|---|
| Relationship | `AgriTechYouth` **is a** `YouthBeneficiary` | `YouthBeneficiary` **has a** `Mentor` |
| Bound | At **compile time**, permanently | At **run time**, reconfigurable |
| Coupling | Tight — subclass depends on parent internals | Loose — only the component's public interface |
| Reuse by | Extending a class | Delegating to an object |

## 2. The fragile base-class problem

Under deep inheritance, a subclass depends not merely on its parent's public
interface but on its **internal implementation**. A change that appears safe in
the base class can silently break distant descendants that the author never
examined.

Suppose `YouthBeneficiary.calculateStipend()` is modified to apply a national
tax deduction. Every subclass that calls `super.calculateStipend()` inherits
the change **without recompilation being required of its author**, and some may
now double-deduct. The base class cannot be altered with confidence because its
descendants' correctness is invisible from where the edit is made.

With composition the rules live inside `MicroGrant`. Changing the grant ceiling
touches **one class**; nothing extends `MicroGrant`, so nothing can be broken by
the change.

## 3. The combinatorial class explosion

A beneficiary varies along several independent dimensions: category (3), has a
mentor or not (2), has a grant or not (2), is urban or rural (2). Modelled by
inheritance, each combination demands its own class:

```
YouthBeneficiary
  └── MentoredYouth
        └── GrantedMentoredYouth
              ├── GrantedMentoredAgriYouth
              ├── GrantedMentoredSoftwareYouth
              └── GrantedMentoredVocationalYouth   ...
```

3 × 2 × 2 × 2 = **24 classes**, and the count **multiplies** with every new
dimension. Composition needs **one** class holding optional components:

```java
public class YouthBeneficiary {
    private Mentor     mentor;   // HAS-A
    private MicroGrant grant;    // HAS-A
}
```

Adding a fourth dimension adds **one field**, not a doubling of the hierarchy.

## 4. Run-time flexibility — the decisive argument

**An object cannot change its class in Java.** If "mentored" is encoded as a
type, then reassigning a youth's mentor is impossible without destroying the
object and rebuilding it as a different class, losing identity and any
references other objects hold.

Composition makes this a one-line operation, demonstrated in the verified run:

```
  -- Hub assigns a mentor --
    mentor : Ojok Patrick (Agronomy, 12 yrs)

  Mentor Ojok is transferred to another district.
    new mentor : Achan Betty (Agribusiness, 7 yrs)
```

The same object changed collaborator while running. Across 30 districts, where
mentors transfer, resign and are reassigned every term, this is not a
convenience but a **functional requirement** that inheritance cannot meet.

Equally, a newly registered youth has **no grant yet**. Composition represents
this naturally as `null`; an is-a hierarchy would need a separate
`UngrantedYouth` class and a type migration that Java does not permit.

## 5. Encapsulation and single responsibility

Composition keeps related rules together and hides them behind an interface.
`MicroGrant` owns approval, the ceiling and the no-overdraw rule, enforcing
them regardless of the caller:

```
  Attempt disbursement BEFORE approval:
    receiveFunds(400,000) -> false
  After approval:
    receiveFunds(400,000) -> true
    receiveFunds(900,000) -> false  (exceeds remaining balance)
```

`YouthBeneficiary` **delegates** rather than implementing money logic itself.
Each class has one reason to change — the Single Responsibility Principle.
Inheritance, by contrast, exposes `protected` members to every descendant,
widening the surface over which an invariant can be violated.

## 6. Testability and parallel development

Components can be tested in isolation and substituted with test doubles: a stub
`MicroGrant` lets disbursement logic be tested without a live mobile-money
gateway. A deep hierarchy forces the entire ancestor chain to be instantiated
before the subclass can be exercised at all. Composition also lets separate
teams own `Mentor`, `MicroGrant` and `YouthBeneficiary` concurrently, each
behind an agreed interface.

## 7. A balanced position

Inheritance is **not** wrong — it is the right tool for genuine, stable is-a
relationships, and this project legitimately uses it for the three beneficiary
categories, which really are kinds of beneficiary. The objection is to **deep,
multi-level** hierarchies used as a mechanism for code reuse.

The practical rules are:

- Keep hierarchies **shallow** — two levels, as in Part (b).
- Inherit only for a true is-a relationship that will **never** change.
- Use composition for anything **optional, replaceable, or varying along an
  independent dimension** — mentors, grants, payment channels, audit logs.
- Prefer **interfaces** for polymorphism and composition for reuse.

## 8. Conclusion

The architect should favour composition because the Youth Project's variation
is **multi-dimensional and changes at run time**, which is precisely the case
inheritance handles worst. Composition yields one flexible class rather than a
combinatorial hierarchy, confines each rule to a single owner so the base class
cannot become fragile, and permits reconfiguration while the system is running
— all essential when the programme must scale across 30 districts and evolve
over a decade of operation.
