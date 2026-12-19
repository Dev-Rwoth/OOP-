/* ============================================================================
 * Qn.2 (d) - COMPOSITION IN PRACTICE
 * ----------------------------------------------------------------------------
 * YouthBeneficiary HAS-A Mentor and HAS-A MicroGrant, rather than inheriting
 * mentoring or funding behaviour from a deep ancestor chain.
 *
 * Benefits demonstrated here:
 *   - The mentor can be REASSIGNED at run time. Inheritance is fixed at
 *     compile time and could never express "this youth changed mentor".
 *   - A youth may have NO grant yet (null), which a rigid is-a hierarchy
 *     such as "GrantedYouth extends Youth" cannot represent without creating
 *     a second class and migrating the object between types - impossible
 *     in Java once an object exists.
 *   - Grant rules live in ONE class. A change to the ceiling touches
 *     MicroGrant only, not a base class that every subclass depends upon.
 * ========================================================================== */

public class YouthBeneficiary {

    private String     beneficiaryId;
    private String     fullName;
    private String     district;
    private String     category;

    private Mentor     mentor;      // HAS-A (composition / delegation)
    private MicroGrant grant;       // HAS-A

    public YouthBeneficiary(String beneficiaryId, String fullName,
                            String district, String category) {
        this.beneficiaryId = beneficiaryId;
        this.fullName      = fullName;
        this.district      = district;
        this.category      = category;
    }

    public String getBeneficiaryId() { return beneficiaryId; }
    public String getFullName()      { return fullName; }
    public String getDistrict()      { return district; }
    public String getCategory()      { return category; }

    public Mentor     getMentor() { return mentor; }
    public MicroGrant getGrant()  { return grant; }

    /* Run-time reconfiguration - impossible with inheritance. */
    public void assignMentor(Mentor mentor) { this.mentor = mentor; }
    public void awardGrant(MicroGrant grant) { this.grant = grant; }

    /* DELEGATION: the beneficiary forwards the request to its component
       instead of implementing the behaviour itself. */
    public boolean receiveFunds(double amount) {
        if (grant == null) return false;
        return grant.disburse(amount);
    }

    public String mentorSummary() {
        return (mentor == null) ? "No mentor assigned" : mentor.toString();
    }

    public String grantSummary() {
        return (grant == null) ? "No grant awarded" : grant.toString();
    }

    @Override
    public String toString() {
        return String.format("%-8s %-15s %-9s %-14s | %s | %s",
                beneficiaryId, fullName, district, category,
                mentorSummary(), grantSummary());
    }
}
