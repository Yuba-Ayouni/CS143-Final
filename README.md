# CS143 Final Project
## WASFA Financial Aid Estimator
This is a project that estimates the total aid that a student may be elegible to receive from WASFA. This estimator also takes into account some additional factors, such as whether or not the student enrolled in college bound. 

### Project Requirements
| Dependency | Version | Notes |
|---|---|---|
| JDK | 17 or newer | Any distribution |
| JavaFX | 21.0.5 | Downloaded automatically by Maven; no manual install needed |
| Maven | 3.6+ | Bundled with both IntelliJ IDEA and Eclipse IDE |

There are no other external dependencies in this project.

### IntelliJ IDEA Instructions
1. **File -> Open**, select the `CS143-Final` folder and open the folder as a project. IntelliJ detects the fact that it's a Maven project through the pom.xml file and will automatically download JavaFX.
2. **File -> Project Structure -> Project** - set **SDK* to JDK 17 or newer. 
3. Open `src/wasfa/ui/Launcher.java` and click the run arrow next to `main` to run the project. 

### Eclipse Instructions
1. **File -> Import -> Maven -> Existing Maven Projects**, browse to the `CS143-Final` folder and make sure that `pom.xml` is checked, then click **Finish**. Eclipse will download JavaFX automatically. 
2. Ensure that Eclipse is set to use JDK 17 or newer. 
3. Find `src/wasfa/ui/Launcher.java` in the Package Explorer and right click the file. Then select Run As -> Java Application.

### Using the Application
The window has three views, selected with the buttons at the top:

**Estimate Aid** (shown at startup)
1. Enter an estimate name, then choose a school, academic calendar (quarter or
   semester), and household size (1–8).
2. Enter yearly household income, credits per term, and high school GPA.
3. Check any that apply: College Bound sign-up, felony conviction, and benefits
   received (SSI, SNAP, TANF).
4. Click **Calculate** to see the estimated award for the selected school, or
   **Compare All Schools** to see the estimate for every school in the catalog.
5. Click **Save Estimate** to keep the result, or **Clear Form** to start over.
   Invalid or missing input shows an error dialog explaining what to fix.

**Saved Estimates**
- Lists saved estimates with summary statistics. Filter by school or search by
  name, and use **Remove Selected** to delete an entry.
- Saved estimates are kept in memory only and are cleared when the program closes.

**About**
- Explains how the estimate is calculated and the program's limitations.