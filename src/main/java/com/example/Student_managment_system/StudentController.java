package com.example.Student_managment_system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Student")
public class StudentController {
  StudentService studentService=new StudentService();
    @GetMapping("/get-student")
    public ResponseEntity<Student> getStudent(@RequestParam("id") int admissionNo){

         Student student=studentService.getStudent(admissionNo);
         return new ResponseEntity<>(student, HttpStatus.OK);
    }
    @GetMapping("/get-student-by-path/{id}")
    public ResponseEntity<Student> getbyPathVariable(@PathVariable("id") int admissionNo){
        Student student=studentService.getbyPathVariable(admissionNo);
        return new ResponseEntity<>(student,HttpStatus.OK);

    }
    @PostMapping("/add")
    public ResponseEntity<String> addStudent(@RequestBody Student student){

        String message= studentService.addStudent(student);
        return new ResponseEntity<>(message,HttpStatus.CREATED);
    }
    @PostMapping("/add-teacher")
    public ResponseEntity<String> add(@RequestBody Teacher  teacher){
        String message= studentService.add(teacher);
        return new ResponseEntity<>(message,HttpStatus.CREATED);
    }
    @GetMapping("/get-teacher-by-name/{name}")
    public ResponseEntity<Teacher> getTeacherByName(@PathVariable("name") String name){
        Teacher teacher=studentService.getTeacherByName(name);
        return new ResponseEntity<>(teacher,HttpStatus.FOUND);
    }

@GetMapping("/get-all-student")
public ResponseEntity<List<String>>  getAllStudent(){
        List<String> students=studentService.getAllStudent();
        return new ResponseEntity<>(students,HttpStatus.FOUND);
}

@DeleteMapping("/delete-teacher-by-name")
public ResponseEntity<String> deleteTeacherByName(@RequestParam("name") String teacherName){
        studentService.deleteTeacherByName(teacherName);
        return new ResponseEntity<>("teacher name deleted succesfully",HttpStatus.ACCEPTED);
}
@PutMapping("/add-student-teacher-pair")
public ResponseEntity<String> addstudentTeacher( @RequestParam Integer studentId,
                                                @RequestParam Integer  teacherId ){
        studentService.addstudentTeacher(studentId,teacherId);
        return new ResponseEntity<>("techer studnt pair added succesfully",HttpStatus.CREATED);

}


}
