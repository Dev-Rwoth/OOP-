# Qn.1 (b) — Written Answer (5 marks)

**Question:** Construct a detailed UML Class Diagram (Class Name, visibility
modifiers +/-/#, attributes with Java data types, methods with return types)
for two core domain classes: `YouthParticipant` and `SkillingCohort`.

Visibility key: `+` public · `-` private · `#` protected · `{static}` is shown
underlined in formal UML.

---

```
┌─────────────────────────────────────────────────────────────────┐
│                      YouthParticipant                           │
├─────────────────────────────────────────────────────────────────┤
│ - nationalId            : String                                │
│ - fullName              : String                                │
│ - age                   : int                                   │
│ - district              : String                                │
│ - skillTrack            : String                                │
│ - grantBalance          : double                                │
│ - attendanceRecord      : boolean[]                             │
│ - mobileMoneyNumber     : String                                │
│ - registrationDate      : LocalDate                             │
│ # isActive              : boolean                               │
│ - totalRegisteredYouths : int                      {static}     │
│ - totalGrantsDisbursed  : double                   {static}     │
│ - MAX_GRANT             : double = 2000000.0  {static final}    │
├─────────────────────────────────────────────────────────────────┤
│ + YouthParticipant(nationalId:String, fullName:String,          │
│                    age:int, district:String, skillTrack:String) │
│ + getNationalId()                : String                       │
│ + getFullName()                  : String                       │
│ + setFullName(name:String)       : void                         │
│ + getAge()                       : int                          │
│ + getDistrict()                  : String                       │
│ + getSkillTrack()                : String                       │
│ + setSkillTrack(track:String)    : void                         │
│ + getGrantBalance()              : double                       │
│ + receiveGrant(amount:double)    : boolean                      │
│ + withdrawGrant(amount:double)   : boolean                      │
│ + markAttendance(session:int, present:boolean)  : void          │
│ + calculateAttendanceRate()      : double                       │
│ + isEligibleForGrant()           : boolean                      │
│ + calculateStipend()             : double                       │
│ # deactivate()                   : void                         │
│ + toString()                     : String                       │
│ + getTotalRegisteredYouths()     : int             {static}     │
│ + printProgramSummary()          : void            {static}     │
└─────────────────────────────────────────────────────────────────┘
                                  ◇
                                  │  aggregation
                         1        │        1..30
       SkillingCohort ────────────┴──────────── YouthParticipant
                              "enrols"
┌─────────────────────────────────────────────────────────────────┐
│                       SkillingCohort                            │
├─────────────────────────────────────────────────────────────────┤
│ - cohortId        : String                                      │
│ - cohortName      : String                                      │
│ - skillTrack      : String                                      │
│ - hubRegion       : String                                      │
│ - mentorName      : String                                      │
│ - startDate       : LocalDate                                   │
│ - endDate         : LocalDate                                   │
│ - capacity        : int                                         │
│ - cohortGrantPool : double                                      │
│ - members         : ArrayList<YouthParticipant>                 │
│ - totalCohorts    : int                            {static}     │
│ - MAX_CAPACITY    : int = 30                  {static final}    │
├─────────────────────────────────────────────────────────────────┤
│ + SkillingCohort(cohortId:String, cohortName:String,            │
│                  skillTrack:String, hubRegion:String,           │
│                  mentorName:String, capacity:int)               │
│ + getCohortId()                        : String                 │
│ + getCohortName()                      : String                 │
│ + getSkillTrack()                      : String                 │
│ + getHubRegion()                       : String                 │
│ + getMentorName()                      : String                 │
│ + setMentorName(name:String)           : void                   │
│ + getCapacity()                        : int                    │
│ + getCohortGrantPool()                 : double                 │
│ + fundGrantPool(amount:double)         : void                   │
│ + enrolParticipant(y:YouthParticipant) : boolean                │
│ + removeParticipant(nationalId:String) : boolean                │
│ + findParticipant(nationalId:String)   : YouthParticipant       │
│ + getEnrolmentCount()                  : int                    │
│ + isFull()                             : boolean                │
│ + disburseGrants(amountEach:double)    : double                 │
│ + calculateAverageAttendance()         : double                 │
│ + listMembers()          : ArrayList<YouthParticipant>          │
│ + generateCohortReport()               : String                 │
│ + getTotalCohorts()                    : int       {static}     │
└─────────────────────────────────────────────────────────────────┘
```

## Relationship

```
SkillingCohort  1  ◇────────────  1..30  YouthParticipant
```

**Aggregation**, shown by a hollow diamond at the `SkillingCohort` end, with
multiplicity **1 cohort to 1..30 participants**.

Aggregation is correct rather than composition because a youth continues to
exist in the national registry if a cohort is dissolved — the cohort does not
own the youth's lifetime. Composition (filled diamond) would wrongly imply the
youth is destroyed with the cohort.

## Supporting types in the implementation

| Type | Purpose |
|---|---|
| `Participant` (abstract class) | Superclass holding state common to all participants |
| `GrantEligible` (interface) | Contract for anything that may receive a micro-grant |
| `MentorParticipant` | Second subclass, demonstrating polymorphic dispatch |

## Design justification

- **Encapsulation:** every attribute is `private`. `grantBalance` changes only
  through `receiveGrant()` / `withdrawGrant()`, which enforce the no-negative
  and UGX 2,000,000 ceiling rules. `listMembers()` returns a defensive copy, so
  no caller can inject a 31st youth into a cohort.
- **Abstraction:** `calculateAttendanceRate()` conceals a `boolean[60]` array
  and the percentage arithmetic; `enrolParticipant()` conceals the capacity,
  duplicate and skill-track checks behind a single verb.
- **Inheritance:** `YouthParticipant extends Participant` reuses `nationalId`,
  `fullName`, `age`, `district`, `isActive` and `registrationDate` rather than
  duplicating them in every participant type.
- **Polymorphism:** `disburseGrants()` iterates over the `GrantEligible`
  interface, not over `YouthParticipant`. A new grant-eligible participant type
  can therefore be added with no change to `SkillingCohort` — the Open/Closed
  Principle, which is what makes a 30-district rollout maintainable.
