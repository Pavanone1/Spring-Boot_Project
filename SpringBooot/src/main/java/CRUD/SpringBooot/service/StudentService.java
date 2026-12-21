
package CRUD.SpringBooot.service;

import CRUD.SpringBooot.entity.Student;
import CRUD.SpringBooot.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // CREATE student
    public Student createStudent(Student studentReq) {

        return studentRepository.save(studentReq);
    }

    // GET student by ID
    public Student getStudent(Long id) {

        Optional<Student> studentOptional = studentRepository.findById(id);

        if (studentOptional.isPresent()) {
            return studentOptional.get();
        }

        return null;
    }

    // GET all students
    public List<Student> getAllStudent() {

        return studentRepository.findAll();
    }

    // UPDATE student
    public Student updateStudent(Long id, Student studentReq) {

        Optional<Student> existingStud = studentRepository.findById(id);

        if (existingStud.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStud.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setEmail(studentReq.getEmail());

        return studentRepository.save(studentToSave);
    }

    // DELETE student
    public Boolean deletedStudent(long id) {

        boolean isStudent = studentRepository.existsById(id);

        if (!isStudent) {
            return false;
        }

        studentRepository.deleteById(id);

        return true;
    }
}
