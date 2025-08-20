package com.example.demo.student

import org.springframework.stereotype.Service

@Service
class StudentService (
    private val studentRepository: StudentRepository
) {

    fun countStudents(): Long {
        return studentRepository.count()
    }

    fun getAllStudents(): List<Student> {
        return studentRepository.findAll()
    }

    fun existsById(id: Int): Boolean {
        return studentRepository.existsById(id)
    }

    fun getStudentById(id: Int): Student? {
        return studentRepository.findById(id).orElse(null)
    }

    fun createStudent(student: Student): Student {
        return studentRepository.save(student)
    }
    fun updateStudent(id: Int, student: Student): Student? {
        return if (studentRepository.existsById(id)) {
            studentRepository.save(student.copy(id = id))
        } else {
            null
        }
    }

    fun deleteStudent(id: Int) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id)
        }
    }

}