package wasfa.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class StudentProfileTest {

    @Test
    void testConstructorSetsFieldsCorrectly() {
        School school = School.UW;
        int householdSize = 4;
        double estimatedIncome = 50000.0;
        double credits = 15.0;
        double gpa = 3.5;
        boolean collegeBoundScholar = true;
        boolean hasFelonyConviction = false;
        List<Benefit> benefits = new ArrayList<>();
        benefits.add(Benefit.TANF);
        Term academicCalendar = Term.Quarter;

        StudentProfile profile = new StudentProfile(school, householdSize, estimatedIncome, credits,
        gpa, collegeBoundScholar, hasFelonyConviction, benefits, academicCalendar);

        assertEquals(school, profile.getSchoolChoice());
        assertEquals(householdSize, profile.getHouseholdSize());
        assertEquals(estimatedIncome, profile.getEstimatedIncome(), 0.001);
        assertEquals(credits, profile.getCredits(), 0.001);
        assertEquals(gpa, profile.getGpa(), 0.001);
        assertTrue(profile.isCollegeBoundScholar());
        assertFalse(profile.hasFelonyConviction());
        assertEquals(benefits, profile.getBenefits());
        assertEquals(academicCalendar, profile.getAcademicCalendar());
    }

    @Test
    void testConstructorHandlesNullBenefits() {
        StudentProfile profile = new StudentProfile(School.UW, 2, 30000.0, 12.0, 
        3.0, false, false, null, Term.Quarter);

        assertNotNull(profile.getBenefits());
        assertTrue(profile.getBenefits().isEmpty());
        assertFalse(profile.hasAutoMaxAid());
    }

    @Test
    void testAddBenefitAddsBenefitToList() {
        StudentProfile profile = new StudentProfile(School.WSU, 3, 60000.0, 12.0, 
        3.0, false, true, null, Term.Semester);

        assertTrue(profile.getBenefits().isEmpty());
        assertFalse(profile.hasAutoMaxAid());

        profile.addBenefit(Benefit.SNAP);
        assertEquals(1, profile.getBenefits().size());
        assertTrue(profile.hasAutoMaxAid());
        assertEquals(Benefit.SNAP, profile.getBenefits().get(0));
    }

    @Test
    void testHasAutoMaxAidReturnsTrueWhenBenefitsExist() {
        List<Benefit> benefits = new ArrayList<>();
        benefits.add(Benefit.SNAP);
        StudentProfile profile = new StudentProfile(School.WWU, 2, 40000.0, 9.0, 
        2.5, true, false, benefits, Term.Semester);

        assertTrue(profile.hasAutoMaxAid());
        assertEquals(1, profile.getBenefits().size());
    }

    @Test
    void testHasAutoMaxAidReturnsFalseWhenNoBenefits() {
        StudentProfile profile = new StudentProfile(School.EWU, 5, 70000.0, 18.0, 
        3.8, false, true, null, Term.Semester);

        assertFalse(profile.hasAutoMaxAid());
        assertEquals(0, profile.getBenefits().size());
    }

    @Test
    void testGettersReturnCorrectValuesWithBenefits() {
        School school = School.CWU;
        int householdSize = 6;
        double estimatedIncome = 80000.0;
        double credits = 6.0;
        double gpa = 2.0;
        boolean collegeBoundScholar = true;
        boolean hasFelonyConviction = false;
        List<Benefit> benefits = new ArrayList<>();
        benefits.add(Benefit.SSI);
        Term academicCalendar = Term.Semester;

        StudentProfile profile = new StudentProfile(school, householdSize, estimatedIncome, credits,
                gpa, collegeBoundScholar, hasFelonyConviction, benefits, academicCalendar);

        assertEquals(school, profile.getSchoolChoice());
        assertEquals(householdSize, profile.getHouseholdSize());
        assertEquals(estimatedIncome, profile.getEstimatedIncome(), 0.001);
        assertEquals(credits, profile.getCredits(), 0.001);
        assertEquals(gpa, profile.getGpa(), 0.001);
        assertTrue(profile.isCollegeBoundScholar());
        assertFalse(profile.hasFelonyConviction());
        assertEquals(benefits, profile.getBenefits());
        assertEquals(academicCalendar, profile.getAcademicCalendar());
    }

    @Test
    void testGettersReturnCorrectValuesWithoutBenefits() {
        School school = School.privSchool;
        int householdSize = 1;
        double estimatedIncome = 90000.0;
        double credits = 3.0;
        double gpa = 4.0;
        boolean collegeBoundScholar = false;
        boolean hasFelonyConviction = true;
        List<Benefit> benefits = new ArrayList<>();
        Term academicCalendar = Term.Semester;

        StudentProfile profile = new StudentProfile(school, householdSize, estimatedIncome, credits,
                gpa, collegeBoundScholar, hasFelonyConviction, benefits, academicCalendar);

        assertEquals(school, profile.getSchoolChoice());
        assertEquals(householdSize, profile.getHouseholdSize());
        assertEquals(estimatedIncome, profile.getEstimatedIncome(), 0.001);
        assertEquals(credits, profile.getCredits(), 0.001);
        assertEquals(gpa, profile.getGpa(), 0.001);
        assertFalse(profile.isCollegeBoundScholar());
        assertTrue(profile.hasFelonyConviction());
        assertEquals(benefits, profile.getBenefits());
        assertEquals(academicCalendar, profile.getAcademicCalendar());
    }
}
