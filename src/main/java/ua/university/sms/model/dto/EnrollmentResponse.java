package ua.university.sms.model.dto;

public class EnrollmentResponse {

    private Long id;
    private Long studentId;
    private String studentFullName;
    private Long courseId;
    private String courseTitle;
    private Double grade;
    private Boolean paid;

    public EnrollmentResponse() {
    }

    public EnrollmentResponse(Long id, Long studentId, String studentFullName,
                              Long courseId, String courseTitle, Double grade, Boolean paid) {
        this.id = id;
        this.studentId = studentId;
        this.studentFullName = studentFullName;
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.grade = grade;
        this.paid = paid;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentFullName() {
        return studentFullName;
    }

    public void setStudentFullName(String studentFullName) {
        this.studentFullName = studentFullName;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public Double getGrade() {
        return grade;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }

    public Boolean getPaid() {
        return paid;
    }

    public void setPaid(Boolean paid) {
        this.paid = paid;
    }
}