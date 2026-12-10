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
