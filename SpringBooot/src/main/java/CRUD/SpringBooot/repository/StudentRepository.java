package CRUD.SpringBooot.repository;

import CRUD.SpringBooot.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface  StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student>  findByIdAndDeletedIsFalse(long id);

    List<Student> findAllByDeletedIsFalse();

    //findBy + fieldName + condition


    }

