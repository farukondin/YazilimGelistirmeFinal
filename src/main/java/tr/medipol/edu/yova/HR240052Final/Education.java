package tr.medipol.edu.yova.HR240052Final;

import java.time.LocalDate;

public class Education {

	private String educationName;
    private String instructorName;
    private String educationType;

    //kurs ise 
    private LocalDate startDate;
    private LocalDate endDate;

    //seminer ise
    private LocalDate educationDate;

    public String getEducationName() {
        return educationName;
    }

    public void setEducationName(String educationName) {
        this.educationName = educationName;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public String getEducationType() {
        return educationType;
    }

    public void setEducationType(String educationType) {
        this.educationType = educationType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalDate getEducationDate() {
        return educationDate;
    }

    public void setEducationDate(LocalDate educationDate) {
        this.educationDate = educationDate;
    }
}
