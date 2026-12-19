# Qn.2 (b) — Written Answer (5 marks)

**Question:** Draw the inheritance hierarchy diagram showing `YouthBeneficiary`
and its three subclasses, then write the Java class headers and parameterised
constructors for `YouthBeneficiary` and `SoftwareDevYouth`, demonstrating
explicit constructor chaining with `super(...)` and field disambiguation with
`this`.

---

## 1. Inheritance hierarchy diagram

```
                      ┌──────────────────────────────┐
                      │      YouthBeneficiary        │   (parent / superclass)
                      ├──────────────────────────────┤
                      │ # beneficiaryId : String     │
                      │ # fullName      : String     │
                      │ # district      : String     │
                      │ # stipend       : double     │
                      ├──────────────────────────────┤
                      │ + calculateStipend() : double│
                      │ + describe()         : String│
                      └──────────────────────────────┘
                                    △
                                    │  extends ("is-a")
            ┌───────────────────────┼───────────────────────┐
            │                       │                       │
┌───────────────────┐   ┌────────────────────┐   ┌──────────────────────────┐
│  AgriTechYouth    │   │  SoftwareDevYouth  │   │ VocationalArtisanYouth   │
├───────────────────┤   ├────────────────────┤   ├──────────────────────────┤
│ - farmAcreage     │   │ - githubRepos      │   │ - toolkitCount           │
│   : double        │   │   : int            │   │   : int                  │
│ - cropYieldTarget │   │ - deployedApps     │   │ - apprenticeshipHours    │
│   : double        │   │   : int            │   │   : int                  │
│                   │   │ - primaryLanguage  │   │ - trade                  │
│                   │   │   : String         │   │   : String               │
├───────────────────┤   ├────────────────────┤   ├──────────────────────────┤
│ + calculateStipend│   │ + calculateStipend │   │ + calculateStipend       │
│ + describe()      │   │ + describe()       │   │ + describe()             │
└───────────────────┘   └────────────────────┘   └──────────────────────────┘
```

The hollow triangle (△) pointing at the parent is UML's **generalisation**
arrow, denoting inheritance. Note that it is a **flat, single-level hierarchy**
— three siblings, not a chain — which is the depth a maintainable design
should prefer.

## 2. Parent class header and parameterised constructor

```java
public class YouthBeneficiary {                    // CLASS HEADER

    protected String beneficiaryId;
    protected String fullName;
    protected String district;
    protected double stipend;

    // PARAMETERISED CONSTRUCTOR
    public YouthBeneficiary(String beneficiaryId, String fullName,
                            String district, double stipend) {

        this.beneficiaryId = beneficiaryId;        // this.field = parameter
        this.fullName      = fullName;
        this.district      = district;
        this.stipend       = stipend;
    }
}
```

**Field disambiguation with `this`.** Each parameter deliberately carries the
same name as its field. Within the constructor the parameter **shadows** the
field, so the bare name refers to the parameter. `this.fullName` is the only
expression that reaches the field.

Written without `this.`, the statement `fullName = fullName;` assigns the
parameter to itself. This is a **silent no-op**: it compiles without error or
warning, yet leaves the field `null`, and the defect surfaces only later as a
`NullPointerException` or a blank entry in a district report.

## 3. Subclass header and parameterised constructor

```java
public class SoftwareDevYouth extends YouthBeneficiary {   // CLASS HEADER

    private int    githubRepos;
    private int    deployedApps;
    private String primaryLanguage;

    // PARAMETERISED CONSTRUCTOR with EXPLICIT super(...) CHAINING
    public SoftwareDevYouth(String beneficiaryId, String fullName,
                            String district, double stipend,
                            int githubRepos, int deployedApps,
                            String primaryLanguage) {

        // STEP 1 — chain to the parent. MUST be the first statement.
        super(beneficiaryId, fullName, district, stipend);

        // STEP 2 — 'this' disambiguates the subclass's own fields.
        this.githubRepos     = githubRepos;
        this.deployedApps    = deployedApps;
        this.primaryLanguage = primaryLanguage;
    }

    @Override
    public double calculateStipend() {
        return super.calculateStipend()            // reuse the inherited rule
                + (deployedApps * 45_000.0)
                + (githubRepos  *  5_000.0);
    }
}
```

## 4. Why `super(...)` is mandatory here

- It must be the **first executable statement**. The parent portion of the
  object must be completely constructed before any subclass field is touched,
  since subclass logic may read inherited state.
- Omitting it causes the compiler to insert an implicit no-argument `super()`.
  Because `YouthBeneficiary` declares **only** a four-argument constructor and
  no no-argument one, that implicit call would not resolve, producing:

  ```
  error: constructor YouthBeneficiary in class YouthBeneficiary
         cannot be applied to given types;  required: String,String,String,double
  ```

- `super(...)` and `this(...)` are **mutually exclusive**, as each must be the
  first statement.

## 5. Verified output

```
Fields set by super(...) in the PARENT:
  beneficiaryId = SD-002
  fullName      = Okello Brian
  district      = Mbarara
  stipend       = 80000.0

Fields set by 'this.' in the SUBCLASS:
  githubRepos     = 14
  deployedApps    = 3
  primaryLanguage = Java
```

Every field is correctly populated, confirming that the parent segment was
built by `super(...)` before the subclass segment was assigned via `this`.
