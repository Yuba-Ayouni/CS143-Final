////
// Name: Yuba Ayouni
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: WasfaCalculator subclass for community college institutions
// that enforces a minimum 2.0 GPA for College Bound eligibility and adds the
// community college College Bound bonus to the institution's maximum WA Grant.
////

package wasfa.model;

public class CTCWasfaCalculator extends WasfaCalculator {

    private static final double CTC_CB_Max = 5595.0;

    @Override
    protected double getCollegeBoundCombinedMax(StudentProfile profile) {
        return CTC_CB_Max;
    }
}