package ua.university.sms.model.dto;

public class CourseResponse {

    private Long id;
    private String title;
    private Integer credits;
    private String semester;
    private Long teacherId;
    private String teacherFullName;

    public CourseResponse() {
    }

    public CourseResponse(Long id, String title, Integer credits, String semester,
                          Long teacherId, String teacherFullName) {
        this.id = id;
        this.title = title;
        this.credits = credits;
        this.semester = semester;
        this.teacherId = teacherId;
        this.teacherFullName = teacherFullName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherFullName() {
        return teacherFullName;
    }

    public void setTeacherFullName(String teacherFullName) {
        this.teacherFullName = teacherFullName;
    }
}