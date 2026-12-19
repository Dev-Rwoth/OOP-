# Qn.1 (a) — Written Answer (4 marks)

**Question:** Distinguish clearly between a Class (blueprint) and an Object
(instance), and between Instance Variables and Class (static) Variables, using
concrete examples from the YouthSkilz Uganda registry.

---

## 1. Class versus Object

| | **Class (blueprint)** | **Object (instance)** |
|---|---|---|
| Nature | A template / type definition; a logical construct | A concrete runtime entity built from that template |
| Memory | No data memory at declaration; only the loaded `.class` | Allocated on the **heap** by `new` |
| Quantity | One `YouthParticipant` class definition | Thousands of `YouthParticipant` objects, one per youth |
| State | Defines *what* attributes exist | Holds the *actual values* of those attributes |
| Analogy | The registration form design | A completed form for one named youth |

```java
// CLASS — the blueprint, written once
public class YouthParticipant {
    private String nationalId;
    private String fullName;
    private int    age;
    private String district;
    private String skillTrack;
    private double grantBalance;
}

// OBJECTS — instances created as youths register at regional hubs
YouthParticipant p1 = new YouthParticipant(
        "CM900121ABCD", "Nakato Sarah", 22, "Gulu", "Tailoring", 500000.0);

YouthParticipant p2 = new YouthParticipant(
        "CF880456EFGH", "Okello Brian", 25, "Mbarara", "Welding", 750000.0);
```

`p1` and `p2` occupy two distinct heap addresses, yet both were stamped from
the single `YouthParticipant` class. Crediting `p1` cannot affect `p2`.

## 2. Instance Variables versus Class (static) Variables

| | **Instance variable** | **Class / static variable** |
|---|---|---|
| Declared | without `static` | with `static` |
| Copies | One copy **per object** | **Exactly one** copy, shared by all |
| Created | With the object, by `new` | At class-loading time |
| Destroyed | When the object is garbage-collected | When the class is unloaded / JVM exits |
| Stored | Heap, inside the object | Class-level memory (Method Area) |
| Accessed via | An object reference — `p1.getGrantBalance()` | The class name — `YouthParticipant.getTotalRegisteredYouths()` |
| Usable before instantiation | No | **Yes** |

```java
public class YouthParticipant {

    // INSTANCE VARIABLES — unique to each youth
    private String nationalId;      // Nakato's ID is not Okello's
    private double grantBalance;    // Nakato: 500,000   Okello: 750,000

    // CLASS (STATIC) VARIABLES — one copy for the whole national programme
    private static int    totalRegisteredYouths = 0;
    private static double totalGrantsDisbursed  = 0.0;
    private static final double MAX_GRANT_PER_YOUTH = 2_000_000.0;

    public YouthParticipant(String nationalId, double grantBalance) {
        this.nationalId   = nationalId;   // 'this' → this object's own copy
        this.grantBalance = grantBalance;
        totalRegisteredYouths++;          // no 'this' → the shared copy
    }
}
```

**Why `totalRegisteredYouths` must be static:** it describes the *programme*,
not any single youth. A youth does not "have" a national registration total. If
50,000 youths register, a static variable maintains **one** accurate counter,
whereas an instance variable would maintain 50,000 separate copies, each
holding the meaningless value 1.

**Why `MAX_GRANT_PER_YOUTH` is `static final`:** the UGX 2,000,000 ceiling is a
single national policy value, identical for every youth and never modified.

## 3. Verified demonstration

Running `PartA_Demo.java` produces:

```
Before: Nakato = UGX 500,000.00 | Okello = UGX 750,000.00
After crediting Nakato 300,000:
        Nakato = UGX 800,000.00 | Okello = UGX 750,000.00  <-- unchanged
  => Each object owns a SEPARATE copy of grantBalance.

Read via the class name  : 3
Read via nakato's object : 3
Read via okello's object : 3
  => ONE shared copy. Correct national total = 3.
```

This confirms both distinctions: instance state is independent per object,
while class state is shared and consistent across every access route.
