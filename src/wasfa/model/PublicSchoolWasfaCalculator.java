////
// Name: Yuba Ayouni
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: WasfaCalculator subclass for four-year public institutions
// that enforces a minimum 2.0 GPA for College Bound eligibility and adds the
// public school College Bound bonus to the institution's maximum WA Grant.
////

package wasfa.model;

public class PublicSchoolWasfaCalculator extends WasfaCalculator {

    @Override
    protected boolean meetsCollegeBoundGpa(StudentProfile profile) {
        return profile.getGpa() >= 2.0;
    }

    @Override
    protected double getCollegeBoundCombinedMax(StudentProfile profile) {
        return School_WAGrant_Max.get(profile.getSchoolChoice()) + publicCBIncome;
    }
}
