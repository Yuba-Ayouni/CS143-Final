////
// Name: Yuba Ayouni
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
// Description: WasfaCalculator subclass for four-year private institutions
// that enforces a minimum 2.0 GPA for College Bound eligibility and adds the
// private school College Bound bonus to the institution's maximum WA Grant.
////

package wasfa.model;

public class PrivateSchoolWasfaCalculator extends WasfaCalculator {

    private static final double private_CB_Max = 13452.0;

    @Override
    protected boolean meetsCollegeBoundGpa(StudentProfile profile) {
        return profile.getGpa() >= 2.0;
    }

    @Override
    protected double getCollegeBoundCombinedMax(StudentProfile profile) {
        return private_CB_Max;
    }
}
