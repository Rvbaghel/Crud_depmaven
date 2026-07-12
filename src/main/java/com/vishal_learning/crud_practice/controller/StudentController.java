package com.vishal_learning.crud_practice.controller;
import com.vishal_learning.crud_practice.entity.Student;
import com.vishal_learning.crud_practice.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
import  java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private StudentRepository studentrepo;

    public StudentController(StudentRepository studentrepo){
        this.studentrepo=studentrepo;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student s1){
        return studentrepo.save(s1);
    }

    @GetMapping
    public List<Student> getAllStudent(){
    return studentrepo.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudentId(@PathVariable Long id){
     return studentrepo.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleterecord(@PathVariable Long id){
        studentrepo.deleteById(id);
        return  "Student Record Are Delect";
    }

    @GetMapping("/demoAPI")
    public String demoAPI(){
        return "API test SuccessFully";
    }

    @PutMapping("/{id}")
    public  Student  UpdateRecord(@PathVariable Long id,@RequestBody Student s1){
        Student exits=studentrepo.findById(id).orElse(null);

        if (exits!=null){
            exits.setName(s1.getName());
            return studentrepo.save(exits);
        }
        return null;
    }
}
