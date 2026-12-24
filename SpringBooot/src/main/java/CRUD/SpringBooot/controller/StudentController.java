
package CRUD.SpringBooot.controller;

import CRUD.SpringBooot.entity.Student;
import CRUD.SpringBooot.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    // Constructor Injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE student
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        Student createdStudent = studentService.createStudent(student);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    // GET student by ID
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable long id) {

        Student studentResp = studentService.getStudent(id);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    // GET all students
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent() {

        List<Student> studentList = studentService.getAllStudent();

        return ResponseEntity.ok(studentList);
    }

    // UPDATE student
    @PostMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable long id,
            @RequestBody Student studentReq) {

        Student studentUpdated = studentService.updateStudent(id, studentReq);

        if (studentUpdated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentUpdated);
    }

    // DELETE student
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable long id) {

        boolean isDeleted = studentService.deletedStudent(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Student deleted successfully");
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deletedStudentSoft(@PathVariable long id) {
        Boolean isDeleted = studentService.deletedStudentSoft(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("StudentSoft deleted successfully");
    }

}
