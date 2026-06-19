package ua.university.sms.repository;

import ua.university.sms.model.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseId(Long courseId);

    List<Enrollment> findByPaidFalse();

    List<Enrollment> findByStudentIdAndPaidFalse(Long studentId);
}