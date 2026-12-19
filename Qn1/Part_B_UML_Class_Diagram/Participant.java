/* ============================================================================
 * Qn.1 (b) - ABSTRACT SUPERCLASS
 * ----------------------------------------------------------------------------
 * PILLAR 1: ABSTRACTION
 *   'Participant' is abstract - it can never be instantiated, because no one
 *   registers as a generic "participant"; they register as a youth, a mentor
 *   or an alumnus. It captures only what ALL participants share.
 *
 * PILLAR 3: INHERITANCE
 *   YouthParticipant EXTENDS Participant and reuses this state and behaviour
 *   instead of duplicating it - the "is-a" relationship.
 *
 * PILLAR 4: POLYMORPHISM
 *   calculateStipend() is declared abstract: every subclass MUST supply its
 *   own version, and the JVM picks the right one at run time.
 * ========================================================================== */

import java.time.LocalDate;

public abstract class Participant {

    /* PILLAR 2: ENCAPSULATION - private state, protected only where subclasses
       legitimately need direct access. */
    private   String    nationalId;
    private   String    fullName;
    private   int       age;
    private   String    district;
    protected boolean   isActive;
    protected LocalDate registrationDate;

    /* Class variable: one shared national counter for EVERY participant type. */
    private static int totalParticipants = 0;

    protected Participant(String nationalId, String fullName, int age, String district) {
        this.nationalId       = nationalId;
        this.fullName         = fullName;
        this.age              = age;
        this.district         = district;
        this.isActive         = true;
        this.registrationDate = LocalDate.now();
        totalParticipants++;
    }

    public String    getNationalId()       { return nationalId; }
    public String    getFullName()         { return fullName; }
    public int       getAge()              { return age; }
    public String    getDistrict()         { return district; }
    public boolean   isActive()            { return isActive; }
    public LocalDate getRegistrationDate() { return registrationDate; }

    public void setFullName(String fullName) {
        if (fullName != null && !fullName.isBlank()) this.fullName = fullName;
    }

    public void setDistrict(String district) {
        if (district != null && !district.isBlank()) this.district = district;
    }

    protected void deactivate() { this.isActive = false; }

    /* ABSTRACT METHOD - no body here. Each subclass defines its own rule.
       This is the hook that makes POLYMORPHISM possible. */
    public abstract double calculateStipend();

    /* Abstract: how each participant type describes its role. */
    public abstract String getRoleDescription();

    public static int getTotalParticipants() { return totalParticipants; }

    @Override
    public String toString() {
        return String.format("%-14s %-16s %-3d %-10s", nationalId, fullName, age, district);
    }
}
