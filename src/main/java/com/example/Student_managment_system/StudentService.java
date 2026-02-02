package com.example.Student_managment_system;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    StudentRepository studentRepository=new StudentRepository();
    public Student getStudent(int admissionNo){
        return studentRepository.getStudent(admissionNo);
    }

    public Student getbyPathVariable(int admissionNo) {
        return studentRepository.getbyPathVariable(admissionNo);
    }

    public String addStudent(Student student) {
        studentRepository.addStudent(student);
        return "student added succesfully";
    }

    public String add(Teacher teacher) {
        studentRepository.add(teacher);
        return "Teacher addeed succesfully";
    }


    public Teacher getTeacherByName(String name) {
        return  studentRepository.getTeacherByName(name);

    }

    public List<String> getAllStudent() {
        studentRepository.getAllStudent();
    }

    public void deleteTeacherByName(String teacherName) {
        studentRepository.deleteTeacherByName(teacherName);
    }

    public void addstudentTeacher(Integer studentId, Integer teacherId) {
        studentRepository.addstudentTeacher(studentId,teacherId);
    }
}
