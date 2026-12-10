# WASFA Financial Aid Estimator Project Report

Kevin Kaminski and Yuba Ayouni · Section HXA · Dec 10, 2026

## 1. Project Overview

The WASFA Financial Aid Estimator is a JavaFX desktop application that estimates a student's Washington College Grant (WA Grant) and College Bound aid. The student enters household and school information and sees an estimated award per term and per year.

**Topic.** The WASFA (Washington Application for State Financial Aid) is a free application for state aid, used by people who do not file the federal FAFSA ([Washington Student Achievement Council](https://wsac.wa.gov/wasfa)).

**Purpose.** Many students from low-income families never apply for state aid because they assume they will not qualify. A quick estimate gives them a reason to apply and a number to plan around.

**Target audience.** Washington high school seniors, current and returning college students, their families, and the counselors who advise them.

**Real-world relevance.** Awards change with income, household size, school, enrollment level, and College Bound status. The application puts those rules in one place and lets a student compare schools before choosing. It produces an estimate only; the school's financial aid office makes the final award.

## 2. Features and Functionality

The application has five main features, spread across the Estimate Aid and Saved Estimates screens.

### Feature 1: Estimate aid

The student chooses a school, academic calendar, and household size, then types income, credits per term, and GPA. Checkboxes record SSI, SNAP, or TANF benefits, College Bound sign-up, and any felony conviction. **Calculate** shows the award per term and per year and whether the College Bound amount applies. Missing or invalid input opens an error dialog.

### Feature 2: Compare all schools

**Compare All Schools** runs the same student information through all seven school options. The results area lists the per-term award, yearly award, and College Bound status for each. A school must still be selected on the form, because the same input checks apply.

### Feature 3: Save an estimate

**Save Estimate** stores the current estimate under the name typed by the student. A blank name becomes "Estimate N", where N is one more than the number saved. Saved estimates last until the program closes.

### Feature 4: Search and filter saved estimates

On the Saved Estimates screen, a drop-down filters by school and a text box searches by name. The list updates as the student types, and the search ignores letter case and surrounding spaces.

### Feature 5: Manage and summarize saved estimates

The student selects an entry and clicks **Remove Selected** to delete it. A summary line shows how many estimates are displayed, their average yearly award, and the highest one.

The window also has an **About** page explaining the rules and limits, and a **Clear Form** button that resets the inputs and results.

## 3. Object-Oriented Design

The project separates calculation and data (`wasfa.model`) from the screens (`wasfa.ui`), so the rules can be tested without opening a window.

| Class | Package | Responsibility |
| --- | --- | --- |
| `StudentProfile` | model | Holds one student's inputs |
| `WasfaCalculator` | model | Abstract base: grant tables, eligibility, award calculation |
| `PublicSchoolWasfaCalculator` | model | College Bound rules for UW, WSU, WWU, EWU, CWU |
| `PrivateSchoolWasfaCalculator` | model | College Bound rules for private four-year colleges |
| `CTCWasfaCalculator` | model | College Bound rules for community and technical colleges |
| `SchoolCatalog` | model | Picks the calculator, names schools, builds comparisons |
| `AidEstimate` | model | One named, calculated result |
| `EstimateHistory` | model | Saved estimates, filtering, statistics |
| `School`, `Term`, `Benefit` | model | Enums for the fixed choices |
| `WasfaApp` | ui | Main window, navigation, About page, error dialog |
| `EstimateView` | ui | Input form, validation, results |
| `SavedView` | ui | Saved list, filter, search, removal |
| `Launcher` | ui | Entry point |

### Inheritance

The three school calculators extend `WasfaCalculator` and reuse its tables and calculation. `WasfaApp` extends JavaFX `Application`, and `EstimateView` and `SavedView` extend `VBox`.

| Calculator | College Bound GPA rule | College Bound yearly amount |
| --- | --- | --- |
| Public four-year | 2.0 or higher (overrides) | School's WA Grant maximum + $500 |
| Private four-year | 2.0 or higher (overrides) | $13,452 |
| Community or technical | None (inherits the default) | $5,595 |

### Polymorphism

`SchoolCatalog.calculatorFor` returns a `WasfaCalculator`, and `AidEstimate` calls it without knowing the subclass. Java runs the matching override at run time:

```java
WasfaCalculator calculator = SchoolCatalog.calculatorFor(profile.getSchoolChoice());
this.perTermAward = calculator.calculateEstimatedAid(profile);
```

`calculateEstimatedAid` is a template method: the base class fixes the steps, and subclasses supply `getCollegeBoundCombinedMax` and, where needed, `meetsCollegeBoundGpa`. `AidEstimate` also overrides `toString`, which the saved list uses to display each entry.

### Encapsulation

Fields in the data and view classes are private. `StudentProfile` and `AidEstimate` expose getters and no setters, and `StudentProfile` copies the benefits list it receives. `EstimateHistory` changes its list only through `add` and `remove`, and `filter` returns a new list.

### Abstract classes and interfaces

`WasfaCalculator` is abstract and declares one abstract method, `getCollegeBoundCombinedMax`, which every subclass must implement. The project defines no interfaces of its own. It uses JavaFX's `EventHandler` interface through lambda expressions.

## 5. JavaFX GUI Design

The application uses one 800 × 700 window with a title and three navigation buttons that stay at the top. A `BorderPane` swaps the center area between Estimate Aid, Saved Estimates, and About, so no extra windows open except error dialogs.

### Estimate Aid screen

&#91;image: image.png\]

A `GridPane` aligns each label with its control: drop-downs for fixed choices, text fields with example prompts for numbers, and checkboxes for yes/no facts. An `HBox` holds the four buttons, and a read-only monospace `TextArea` shows results.

### School comparison

&#91;image: image.png\]

The spacing keeps the school, per-term, per-year, and College Bound columns aligned.

### Saved Estimates screen

&#91;image: image.png\]

&#91;image: image.png\]

The school filter and search box sit above a `ListView`, with **Remove Selected** and the summary line below it. The screen refreshes each time it is opened.

### Error dialog

&#91;image: image.png\]

The dialog names the problem field, and the form keeps what the student typed.

### About page

&#91;image: image.png\]

This page explains how awards are estimated and states the limits of the tool.

## 6. Implementation and Algorithms

The screens collect and check input, build a `StudentProfile`, and hand it to the model, which does all the calculation.

### Award calculation

1. Set terms per year: 3 for quarters, 2 for semesters.
2. Find the enrollment multiplier from credits.
3. If the student qualifies for College Bound, use the College Bound yearly amount. Otherwise, use the school's maximum WA Grant × the income percentage.
4. Divide by terms per year, apply the multiplier, and round to whole dollars.
5. Multiply the rounded term award by terms per year to get the yearly figure.

**College Bound eligibility** requires College Bound sign-up, no felony conviction, any GPA rule for the school type, and either income at or below 65% of Median Family Income (MFI) or receipt of SSI, SNAP, or TANF. Benefits affect only this test, not the standard WA Grant.

**Enrollment multiplier.** Below 3 credits (quarter) or 2 credits (semester), the multiplier is 0. Otherwise credits are rounded to the nearest half, divided by 12, rounded to two decimals, and capped at 1.0.

**Income percentage.** Household sizes above 8 use the size-8 limits.

| Income band | Share of school maximum | Limit for a household of 4 |
| --- | --- | --- |
| Up to 60% MFI | 100% | $83,500 |
| Up to 65% MFI | 60% | $90,500 |
| Up to 70% MFI | 50% | $97,500 |
| Up to 75% MFI | 24.5% | $104,500 |
| Up to 100% MFI | 10% | $139,500 |
| Above 100% MFI | 0% | Over $139,500 |

### Collections

- `HashMap` stores each school's maximum grant and the five income-limit tables for direct lookup by school or household size.
- `ArrayList` stores saved estimates, selected benefits, filter matches, and comparison results.
- Enums limit school, term, and benefit to valid values.

### Search and statistics

`EstimateHistory.filter` makes one pass over the list, keeping entries that match both the school and the search text. The average and highest award are also single passes, so all three run in O(n) time.

### Event handling

Buttons use `setOnAction` with lambda expressions. The school filter refreshes on selection, and the search box refreshes on each key release.

### Input validation

Each drop-down must have a selection. Income cannot be negative, credits must be 0 to 30, and GPA 0.0 to 4.0; `$` signs and commas are removed first. Failures throw `IllegalArgumentException`, which the button handlers catch and show in a dialog.

## 7. Testing

All 17 unit tests passed, and all 19 feature test cases below returned the expected results.

### Unit tests

| Test class | Tests | What it checks | Result |
| --- | --- | --- | --- |
| `WasfaCalculatorTest` | 5 | Terms, multiplier, eligibility, income tiers, awards | Passed |
| `StudentProfileTest` | 7 | Constructor, getters, benefits | Passed |
| `PublicSchoolWasfaCalculatorTest` | 2 | GPA boundary at 2.0 | Passed |
| `PrivateSchoolWasfaCalculatorTest` | 2 | GPA boundary at 2.0 | Passed |
| `CTCWasfaCalculatorTest` | 1 | College Bound award | Passed |

These ran on Java 21 with a minimal substitute for the JUnit library, not JUnit itself.

### Feature test cases

T1 to T13 called the model classes directly. T14 to T19 ran the screen classes' button actions with substitute JavaFX controls, so on-screen appearance was not tested. T1 to T3 use quarters; credits are per term. HH means household size.

| ID | Input or action | Expected result | Actual result | Status |
| --- | --- | --- | --- | --- |
| T1 | "Fall plan": UW, HH 4, $60,000, 15 credits, GPA 3.2 | $4,401 per term, $13,203 per year | $4,401, $13,203 | Pass |
| T2 | "CB plan": EWU, HH 3, $50,000, 12 credits, GPA 3.0, College Bound | $2,845, $8,535, College Bound yes | $2,845, $8,535, yes | Pass |
| T3 | "Part time": CTC, HH 2, $65,000, 6 credits, GPA 2.5 | $425, $1,275 | $425, $1,275 | Pass |
| T4 | UW, HH 1, $80,000, 12 credits (above 100% MFI) | $0 | $0 | Pass |
| T5 | UW, HH 1, $30,000, 2 credits, quarter | $0 (below minimum credits) | $0 | Pass |
| T6 | T2 with felony conviction checked | Standard grant: $2,678, College Bound no | $2,678, no | Pass |
| T7 | T2 with income $150,000 and SNAP | College Bound: $2,845 | $2,845, yes | Pass |
| T8 | Compare all schools using T1 inputs | Seven rows; yearly: UW $13,203, WSU $12,699, WWU $8,805, EWU $8,034, CWU $8,616, private $6,477, CTC $5,094 | Same seven values | Pass |
| T9 | Save T1 to T3, filter by EWU | Only "CB plan" | Only "CB plan" | Pass |
| T10 | Search " PLAN " | "Fall plan" and "CB plan" | Both returned | Pass |
| T11 | Summary of T1 to T3 | Average $7,671; highest "Fall plan" | $7,671, "Fall plan" | Pass |
| T12 | Remove "CB plan" | Two remain; average $7,239 | Two, $7,239 | Pass |
| T13 | UW, semester, HH 3, $40,000, 12 credits | $6,602 per term, $13,204 per year | $6,602, $13,204 | Pass |
| T14 | Income "abc", then Calculate | Dialog: "Household income must be a number." | Same message | Pass |
| T15 | GPA "4.5", then Calculate | Dialog: "GPA must be between 0.0 and 4.0." | Same message | Pass |
| T16 | No school selected, then Calculate | Dialog: "Please select a school." | Same message | Pass |
| T17 | Blank name, save with an empty history | Saved as "Estimate 1" | Saved as "Estimate 1" | Pass |
| T18 | Remove Selected with nothing selected | Dialog: "Select an estimate in the list to remove." | Same message; nothing removed | Pass |
| T19 | Click Clear Form | All inputs and results are cleared | All inputs and results cleared | Pass |

\*The rest of the report are included in the files&#32;

- Challenge\_Notes.md
- README.md
- TeamContributions.md
- WasfaApp UML Diagram.png
