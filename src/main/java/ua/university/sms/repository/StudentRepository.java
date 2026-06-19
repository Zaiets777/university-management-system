package ua.university.sms.repository;

import ua.university.sms.model.entity.Student;
import ua.university.sms.model.entity.StudentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByStatus(StudentStatus status);

    List<Student> findByYear(Integer year);

    List<Student> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName);

    List<Student> findByEmailContainingIgnoreCase(String email);
}