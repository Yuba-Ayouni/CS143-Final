package wasfa.model;

public class CTCWasfaCalculator extends WasfaCalculator {

    private static final double CTC_CB_Max = 5595.0;

    @Override
    protected double getCollegeBoundCombinedMax(StudentProfile profile) {
        return CTC_CB_Max;
    }
}