package ua.university.sms.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CourseRequest {

    @NotBlank(message = "Назва курсу не може бути порожньою")
    private String title;

    @NotNull(message = "Кількість кредитів обов'язкова")
    @Positive(message = "Кількість кредитів має бути позитивним числом")
    private Integer credits;

    private String semester;

    @NotNull(message = "ID викладача обов'язковий")
    private Long teacherId;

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
}