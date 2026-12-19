# Qn.1 (c) — Written Answer (5 marks)

**Question:** A junior developer declared `totalRegisteredYouths` as an instance
variable rather than a static variable, and wrote a non-static method
`printProgramSummary()` that attempts to print cohort statistics before any
`YouthParticipant` object is instantiated. Analyse the memory and
compilation/runtime failures this causes.

---

## 1. The governing principle

A **static (class) member** belongs to the class itself. It is created when the
class is loaded by the JVM and exists before, and independently of, any object.
An **instance member** belongs to an individual object, is created by `new`, and
is reachable only through an implicit `this` reference. Consequently, **a static
context possesses no `this`, and therefore cannot access any instance member.**

Both of the developer's defects follow from a single conceptual error: they have
modelled a **programme-level fact as an object-level attribute**.
`totalRegisteredYouths` is a property of the YouthSkilz national initiative, not
of any individual youth — no youth "possesses" a national registration total.
This is an **abstraction failure**, and because Java's memory layout follows the
declaration, a wrong abstraction produces wrong memory and wrong results.

## 2. Memory failures

**(i) Redundant allocation.** Every `YouthParticipant` object carries its own
4-byte `int` field on the heap. For 50,000 registered youths this is
50,000 x 4 = 200,000 bytes (~195 KB) of entirely duplicated data, storing one
conceptual value 50,000 times, plus object padding overhead.

**(ii) Loss of a single source of truth.** Each copy is initialised to `0` and
incremented exactly once by its own constructor. Therefore **every object
reports 1**, however many youths are registered. The national total is not
merely inaccurate — it was never accumulated anywhere, so it is
**unrecoverable** by any subsequent query.

**(iii) Lifetime coupling.** When a youth object is dereferenced and
garbage-collected, its private counter is destroyed with it. Programme
statistics thus depend on object lifetime, which is semantically absurd for a
figure subject to Ministry audit.

**(iv) No class-level entry point.** The value resides inside a heap object
rather than in class-level storage, so the total cannot be read without first
constructing an object — and that construction itself increments the counter,
corrupting the very figure being queried.

(Static fields are held in class-level memory: the Method Area in the classical
JVM specification; in HotSpot from Java 8 onward they reside in the
`java.lang.Class` object on the heap, while metadata moved to Metaspace.)

## 3. Compilation failure

`main()` is declared `static`, so it executes while the class is merely
**loaded** — before any object exists. To invoke the non-static
`printProgramSummary()`, the compiler must supply a receiver and rewrite the
call as `this.printProgramSummary()`. In a static context there is no `this` to
bind, so the compiler rejects the program:

```
error: non-static method printProgramSummary() cannot be referenced
       from a static context
```

**The program never reaches runtime.** Qualifying the call as
`YouthParticipant.printProgramSummary()` does not help, because a class name
supplies no `this` either.

The mirror error arises if the developer makes the *method* static but leaves
the *variable* non-static:

```
error: non-static variable totalRegisteredYouths cannot be referenced
       from a static context
```

for the identical reason. **Both members must be static together.**

## 4. Runtime failures

**Scenario 1 — `NullPointerException`.** If the reference is declared but never
instantiated (`YouthParticipant p; p.printProgramSummary();`), the JVM
dereferences `null` and throws at runtime.

**Scenario 2 — silent logical corruption (the more dangerous outcome).** If the
developer instantiates a throwaway object merely to satisfy the compiler
(`new YouthParticipant().printProgramSummary();`), the code compiles and runs
with no error, but a **phantom youth has been registered purely to print a
report**, and the figure printed is `1` irrespective of true enrolment. The
system reports a confidently wrong number to the Ministry with no exception, no
warning and no stack trace. For a programme disbursing public funds across 30
districts, a **silent reporting error is materially worse than a crash**,
because a crash is noticed.

## 5. Corrected implementation

```java
public class YouthParticipant {

    private String nationalId;          // instance state: per youth
    private double grantBalance;

    private static int    totalRegisteredYouths = 0;   // FIX 1: one shared copy
    private static double totalGrantsDisbursed  = 0.0;

    public YouthParticipant(String nationalId, double grantBalance) {
        this.nationalId   = nationalId;
        this.grantBalance = grantBalance;
        totalRegisteredYouths++;        // updates the single shared copy
    }

    public static void printProgramSummary() {         // FIX 2: now static
        System.out.println("Registered youths : " + totalRegisteredYouths);
        System.out.println("Grants disbursed  : UGX " + totalGrantsDisbursed);
    }

    public static void main(String[] args) {
        YouthParticipant.printProgramSummary();        // works with 0 objects
        new YouthParticipant("CM001", 500000.0);
        new YouthParticipant("CM002", 750000.0);
        new YouthParticipant("CM003", 600000.0);
        YouthParticipant.printProgramSummary();        // correctly prints 3
    }
}
```

Verified output:

```
Registered youths : 0
Grants disbursed  : UGX 0.0
Registered youths : 3
Grants disbursed  : UGX 1850000.0
```

## 6. Conclusion

Both defects reduce to one rule: **state shared by all instances must be
declared `static`, and behaviour that reports on the class rather than on an
object must likewise be `static`.** Encapsulation is preserved by keeping the
static counters `private` and exposing them only through static getters, so no
external code can fabricate a national total.
