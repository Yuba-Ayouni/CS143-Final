////
// Name: Yuba Ayouni
// Section: HXA
// Program Name: WASFA Financial Aid Estimator
//
// Description: Data storing class that stores a student's financial aid profile,
// including school choice, household size, income, credits, GPA, College Bound
// status (including felon status), academic calendar, and qualifying public 
// assistance benefits.
////

package wasfa.model;

import java.util.ArrayList;
import java.util.List;

public class StudentProfile {

    private School schoolChoice;
    private int householdSize;
    private double estimatedIncome;
    private double credits;
    private double gpa;
    private boolean collegeBoundScholar;
    private boolean hasFelonyConviction;
    private List<Benefit> benefits;
    private Term academicCalendar;

    public StudentProfile(School schoolChoice, int householdSize, double estimatedIncome,
            double credits, double gpa, boolean collegeBoundScholar, boolean hasFelonyConviction,
            List<Benefit> benefits, Term academicCalendar) {

        this.schoolChoice = schoolChoice;
        this.householdSize = householdSize;
        this.estimatedIncome = estimatedIncome;
        this.credits = credits;
        this.gpa = gpa;
        this.collegeBoundScholar = collegeBoundScholar;
        this.hasFelonyConviction = hasFelonyConviction;
        this.academicCalendar = academicCalendar;

        this.benefits = new ArrayList<>();
        if (benefits != null) {
            this.benefits.addAll(benefits);
        }
    }

    public void addBenefit(Benefit benefit) {
        if (benefit != null) {
            benefits.add(benefit);
        }
    }

    public boolean hasAutoMaxAid() {
        return !benefits.isEmpty();
    }

    public School getSchoolChoice() {
        return schoolChoice;
    }

    public int getHouseholdSize() {
        return householdSize;
    }

    public double getEstimatedIncome() {
        return estimatedIncome;
    }

    public double getCredits() {
        return credits;
    }

    public double getGpa() {
        return gpa;
    }

    public boolean isCollegeBoundScholar() {
        return collegeBoundScholar;
    }

    public boolean hasFelonyConviction() {
        return hasFelonyConviction;
    }

    public List<Benefit> getBenefits() {
        return benefits;
    }

    public Term getAcademicCalendar() {
        return academicCalendar;
    }
}