/* ============================================================================
 * Qn.1 (b) - INTERFACE (pure ABSTRACTION)
 * ----------------------------------------------------------------------------
 * An interface is a CONTRACT with no implementation. Any class that can
 * legally receive money from the YouthSkilz grant pool must implement it.
 * This lets SkillingCohort.disburseGrants() work on the CONTRACT, not on a
 * concrete class - loose coupling, the basis of a 30-district rollout.
 * ========================================================================== */

public interface GrantEligible {

    double MINIMUM_ATTENDANCE_RATE = 75.0;   // implicitly public static final

    boolean isEligibleForGrant();
    boolean receiveGrant(double amount);
    double  getGrantBalance();

    /* default method: shared behaviour supplied by the interface itself. */
    default String eligibilityStatus() {
        return isEligibleForGrant() ? "ELIGIBLE" : "NOT ELIGIBLE";
    }
}
