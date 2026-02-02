package com.example.Student_managment_system;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class StudentRepository {
    HashMap<Integer,Student> studentdb=new HashMap<>();
    HashMap<Integer,Teacher> teacherdb=new HashMap<>();
    HashMap<Integer,List<Integer>>teacherStudentdb=new HashMap<>();
    public Student getStudent(int admissionNo){
       return  studentdb.get(admissionNo);

    }

    public Student getbyPathVariable(int admissionNo) {
        return studentdb.get(admissionNo);
    }

    public  void addStudent(Student student) {
        studentdb.put(student.getAdmissionNo(),student);
    }

    public void add(Teacher teacher) {
        teacherdb.put(teacher.getId(),teacher);
    }



    public Teacher getTeacherByName(String name) {
        for(Integer teacherId:teacherdb.keySet()){
            if(teacherdb.get(teacherId).getName().equals(name)){
                return teacherdb.get(teacherId);
            }
        }
        return null;
    }



    public List<String> getAllStudent() {
        List<String> students=new ArrayList<>();
        for(Integer id: studentdb.keySet()){
            students.add(studentdb.get(id).getName());
        }
        return students;
    }

    public void deleteTeacherByName(String teacherName) {
        int teacherId=-1;
        for(Integer Id: teacherdb.keySet()){
            if(teacherdb.get(Id).getName().equals(teacherName)){
                teacherId=Id;
                break;
            }
        }
            if(teacherId!=-1){
                studentdb.remove(teacherId);
                teacherStudentdb.remove(teacherId);
            }
    }

    public void addstudentTeacher(Integer studentId, Integer teacherId) {
        if(teacherdb.containsKey(teacherId)&&studentdb.containsKey(studentId)){
            if(!teacherStudentdb.containsKey(teacherId)){
                teacherStudentdb.put(teacherId,new ArrayList<>());
            }
            teacherStudentdb.get(teacherId).add(studentId);
        }
    }
}
