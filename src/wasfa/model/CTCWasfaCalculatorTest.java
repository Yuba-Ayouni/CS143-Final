package wasfa.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CTCWasfaCalculatorTest {

    private final CTCWasfaCalculator CTCCalculator = new CTCWasfaCalculator();

    @Test
    void testGetCollegeBoundCombinedMaxReturnsCTCMax() {
        StudentProfile profile = new StudentProfile(School.CTC, 1, 30000.0, 12.0, 3.5, true, false, null, Term.Quarter);
        assertEquals(5595.0, CTCCalculator.getCollegeBoundCombinedMax(profile), 0.001);
    }

    @Test
    void testCalculateAidForCollegeBound() {
        StudentProfile profile = new StudentProfile(School.CTC, 1, 30000.0, 12.0, 3.5, true, false, null, Term.Quarter);
        assertEquals(1865.0, CTCCalculator.calculateEstimatedAid(profile), 0.001);
    }
}

