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
      validatePassport(studentDTO.getSeries(), studentDTO.getNumber());
      return studentService.getStudent(studentDTO.getSeries(), studentDTO.getNumber());
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }
  }

  public boolean deleteStudent(DeleteStudentDTO studentDTO) {
    validatePassport(studentDTO.getSeries(), studentDTO.getNumber());
    return studentService.deleteStudent(studentDTO.getSeries(), studentDTO.getNumber());
  }

  public boolean saveStudent(SaveStudentDTO saveStudentDTO) {
    validatePassport(saveStudentDTO.getSeries(), saveStudentDTO.getNumber());
    Faculty faculty = findFacultyByName(saveStudentDTO.getFacultyName());
    if (faculty == null) {
      throw new IllegalArgumentException("Факультет с названием '" + saveStudentDTO.getFacultyName() + "' не найден!");
    }
    return studentService.saveStudent(
        saveStudentDTO.getName(),
        saveStudentDTO.getLastName(),
        saveStudentDTO.getSeries(),
        saveStudentDTO.getNumber(),
        saveStudentDTO.getBirthDate(),
        saveStudentDTO.getBirthPlace(),
        faculty,
        saveStudentDTO.getPhoneNumber(),
        saveStudentDTO.getEMail(),
        saveStudentDTO.getAddress()
    );
  }


  public void validateFaculty(String facultyName) {
    if (findFacultyByName(facultyName) == null) {
      throw new IllegalArgumentException("Факультет с названием '" + facultyName + "' не найден!");
    }
  }

  private Faculty findFacultyByName(String name) {
    return FACULTIES
        .stream()
        .filter(fac -> fac.getName().equals(name))
        .findFirst()
        .orElse(null);
  }
}