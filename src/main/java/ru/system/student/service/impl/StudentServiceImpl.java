package ru.system.student.service.impl;

import static ru.system.student.database.Database.FACULTIES;
import static ru.system.student.database.Database.STUDENTS;

import java.time.LocalDate;
import ru.system.student.model.Faculty;
import ru.system.student.model.Passport;
import ru.system.student.model.Student;
import ru.system.student.service.StudentService;

public class StudentServiceImpl implements StudentService {

  @Override
  public String getStudent(String series, String number) {
    Passport passport = STUDENTS.keySet()
        .stream()
        .filter(student -> student.getSeries().equals(series) && student.getNumber().equals(number))
        .findFirst()
        .orElse(null);
    if (passport == null){
      return "Студента с подобными данными в системе нет!";
    }
    return STUDENTS.get(passport).toString();
  }

  @Override
  public boolean deleteStudent(String series, String number) {
    Passport passport = STUDENTS.keySet()
        .stream()
        .filter(student -> student.getSeries().equals(series) && student.getNumber().equals(number))
        .findFirst()
        .orElse(null);
    if (passport == null){
      return false;
    } else
    {
      STUDENTS.remove(passport);
      return true;
    }
  }

  @Override
  public boolean saveStudent(String name, String lastName, String series, String number,
      LocalDate birthDate, String birthPlace, Faculty faculty,
      String phoneNumber, String eMail, String address) {


    boolean exists = STUDENTS.keySet().stream()
        .anyMatch(p -> p.getSeries().equals(series) && p.getNumber().equals(number));

    if (exists) {
      throw new IllegalArgumentException("Студент с такой серией и номером паспорта уже существует!");
    }


    Passport passport = new Passport(name, lastName, birthDate, birthPlace, series, number);
    Student student = new Student(phoneNumber, eMail, address, faculty);
    STUDENTS.put(passport, student);
    return true;
  }
}
