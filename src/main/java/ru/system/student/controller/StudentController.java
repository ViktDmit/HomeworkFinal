package ru.system.student.controller;

import static ru.system.student.database.Database.FACULTIES;
import static ru.system.student.validation.StudentValidation.validatePassport;

import ru.system.student.dto.DeleteStudentDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;
import ru.system.student.model.Faculty;
import ru.system.student.service.StudentService;
import ru.system.student.service.impl.StudentServiceImpl;

public class StudentController {

  StudentService studentService = new StudentServiceImpl();

  public String getStudent(GetStudentDTO studentDTO) {
    try {
      validatePassport(studentDTO.series(), studentDTO.number());
      return studentService.getStudent(studentDTO.series(), studentDTO.number());
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }
  }

  public boolean deleteStudent(DeleteStudentDTO studentDTO) {
    validatePassport(studentDTO.series(), studentDTO.number());
    return studentService.deleteStudent(studentDTO.series(), studentDTO.number());
  }

  public boolean saveStudent(SaveStudentDTO saveStudentDTO) {
    validatePassport(saveStudentDTO.series(), saveStudentDTO.number());
    Faculty faculty = getFacultyOrThrow(saveStudentDTO.facultyName());
    return studentService.saveStudent(
        saveStudentDTO.name(),
        saveStudentDTO.lastName(),
        saveStudentDTO.series(),
        saveStudentDTO.number(),
        saveStudentDTO.birthDate(),
        saveStudentDTO.birthPlace(),
        faculty,
        saveStudentDTO.phoneNumber(),
        saveStudentDTO.eMail(),
        saveStudentDTO.address()
    );
  }

  public void validateFaculty(String facultyName) {
    getFacultyOrThrow(facultyName);
  }

  private Faculty getFacultyOrThrow(String facultyName) {
    return FACULTIES.stream()
        .filter(fac -> fac.name().equals(facultyName))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException(
            "Факультет с названием '" + facultyName + "' не найден!"));
  }
}