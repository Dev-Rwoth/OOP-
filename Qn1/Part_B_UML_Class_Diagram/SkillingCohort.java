/* ============================================================================
 * Qn.1 (b) - CORE DOMAIN CLASS #2 : SkillingCohort
 * ----------------------------------------------------------------------------
 * RELATIONSHIP: SkillingCohort  1 <>------ 1..30  YouthParticipant
 *               AGGREGATION (hollow diamond) - a youth still exists in the
 *               national registry after a cohort is dissolved, so this is
 *               aggregation, NOT composition.
 *
 * PILLARS:
 *   ABSTRACTION   - enrolParticipant() hides the ArrayList, the duplicate
 *                   check and the capacity check behind one verb.
 *   ENCAPSULATION - 'members' is private; outsiders cannot add a 31st youth
 *                   or insert a duplicate national ID by reaching into the list.
 *   POLYMORPHISM  - disburseGrants() is written against the GrantEligible
 *                   INTERFACE, so any future grant-eligible participant type
 *                   works with no change to this class (Open/Closed Principle).
 * ========================================================================== */

import java.time.LocalDate;
import java.util.ArrayList;

public class SkillingCohort {

    /* ---- INSTANCE VARIABLES ---- */
    private String    cohortId;
    private String    cohortName;
    private String    skillTrack;
    private String    hubRegion;
    private String    mentorName;
    private LocalDate startDate;
    private LocalDate endDate;
    private int       capacity;
    private double    cohortGrantPool;

    /* AGGREGATION realised as a collection of references. */
    private ArrayList<YouthParticipant> members;

    /* ---- CLASS VARIABLES ---- */
    private static int totalCohorts = 0;
    private static final int MAX_CAPACITY = 30;

    public SkillingCohort(String cohortId, String cohortName, String skillTrack,
                          String hubRegion, String mentorName, int capacity) {
        this.cohortId   = cohortId;
        this.cohortName = cohortName;
        this.skillTrack = skillTrack;
        this.hubRegion  = hubRegion;
        this.mentorName = mentorName;
        this.capacity   = Math.min(Math.max(capacity, 1), MAX_CAPACITY);  // guard
        this.members    = new ArrayList<>();
        this.startDate  = LocalDate.now();
        this.endDate    = startDate.plusMonths(6);
        this.cohortGrantPool = 0.0;
        totalCohorts++;
    }

    /* ---- ENCAPSULATED ACCESSORS ---- */
    public String getCohortId()                 { return cohortId; }
    public String getCohortName()               { return cohortName; }
    public String getSkillTrack()               { return skillTrack; }
    public String getHubRegion()                { return hubRegion; }
    public String getMentorName()               { return mentorName; }
    public void   setMentorName(String name)    {
        if (name != null && !name.isBlank()) this.mentorName = name;
    }
    public int     getCapacity()                { return capacity; }
    public double  getCohortGrantPool()         { return cohortGrantPool; }
    public void    fundGrantPool(double amount) { if (amount > 0) cohortGrantPool += amount; }
    public int     getEnrolmentCount()          { return members.size(); }
    public boolean isFull()                     { return members.size() >= capacity; }

    /* Defensive copy: callers get the data but cannot corrupt the roster. */
    public ArrayList<YouthParticipant> listMembers() {
        return new ArrayList<>(members);
    }

    /* ---- CORE BEHAVIOUR ---- */
    public boolean enrolParticipant(YouthParticipant youth) {
        if (youth == null)                                     return false;
        if (isFull())                                          return false;
        if (findParticipant(youth.getNationalId()) != null)     return false;  // no duplicates
        if (!youth.getSkillTrack().equalsIgnoreCase(skillTrack)) return false; // track must match
        return members.add(youth);
    }

    public boolean removeParticipant(String nationalId) {
        YouthParticipant y = findParticipant(nationalId);
        return y != null && members.remove(y);
    }

    public YouthParticipant findParticipant(String nationalId) {
        for (YouthParticipant y : members) {
            if (y.getNationalId().equalsIgnoreCase(nationalId)) return y;
        }
        return null;
    }

    /* POLYMORPHIC DISBURSEMENT: the loop variable is the INTERFACE type.
       It never mentions YouthParticipant - any GrantEligible type works. */
    public double disburseGrants(double amountEach) {
        double totalPaid = 0.0;
        for (GrantEligible g : members) {
            if (cohortGrantPool < amountEach) break;          // pool exhausted
            if (g.isEligibleForGrant() && g.receiveGrant(amountEach)) {
                cohortGrantPool -= amountEach;
                totalPaid       += amountEach;
            }
        }
        return totalPaid;
    }

    public double calculateAverageAttendance() {
        if (members.isEmpty()) return 0.0;
        double sum = 0.0;
        for (YouthParticipant y : members) sum += y.calculateAttendanceRate();
        return sum / members.size();
    }

    public String generateCohortReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("================================================================================\n");
        sb.append(String.format("COHORT %s : %s%n", cohortId, cohortName));
        sb.append(String.format("Track: %-12s  Hub: %-10s  Mentor: %s%n", skillTrack, hubRegion, mentorName));
        sb.append(String.format("Enrolled: %d/%d   Avg attendance: %.1f%%   Pool: UGX %,.2f%n",
                members.size(), capacity, calculateAverageAttendance(), cohortGrantPool));
        sb.append("--------------------------------------------------------------------------------\n");
        if (members.isEmpty()) {
            sb.append("  (no participants enrolled)\n");
        } else {
            for (YouthParticipant y : members) sb.append("  ").append(y).append("\n");
        }
        sb.append("================================================================================\n");
        return sb.toString();
    }

    public static int getTotalCohorts() { return totalCohorts; }

    @Override
    public String toString() {
        return String.format("%s (%s) - %d/%d enrolled, mentor %s",
                cohortName, cohortId, members.size(), capacity, mentorName);
    }
}
