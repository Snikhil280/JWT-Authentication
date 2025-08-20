package com.example.demo.student

import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/students")
class StudentController(
    private val  studentService: StudentService
) {
    @GetMapping("/count")
    fun countStudent() = studentService.countStudents()

    @GetMapping("/all")
    fun getAllStudents() = studentService.getAllStudents()

    @GetMapping("/exists/{id}")
    fun existsById(@PathVariable("id") id: Int) = studentService.existsById(id)

    @GetMapping("/{id}")
    fun getStudentById(@PathVariable("id") id: Int) = studentService.getStudentById(id) ?: "Student not found"

    @PostMapping("/create")
    fun createStudent(@RequestBody student: Student) = studentService.createStudent(student)

    @PostMapping("/update/{id}")
    fun updateStudent(
        @PathVariable("id") id: Int,
        @RequestBody student: Student): String {
        return studentService.updateStudent(id, student)?.let {
            "Student updated successfully"
        } ?: "Student not found"
    }

    @DeleteMapping("/{id}")
    fun deleteStudent(@PathVariable("id") id: Int): String {
        return if (studentService.existsById(id)) {
            studentService.deleteStudent(id)
            "Student deleted successfully"
        } else {
            "Student not found"
        }
    }

}