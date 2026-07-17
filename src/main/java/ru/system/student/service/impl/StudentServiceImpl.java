package ru.system.student.service.impl;

import static ru.system.student.database.Database.STUDENTS;

import java.time.LocalDate;
import ru.system.student.model.Faculty;
import ru.system.student.model.Passport;
import ru.system.student.model.Student;
import ru.system.student.service.StudentService;

public class StudentServiceImpl implements StudentService {

  private Passport findPassportBySeriesAndNumber(String series, String number) {
    return STUDENTS.keySet().stream()
        .filter(p -> p.series().equals(series) && p.number().equals(number))
        .findFirst()
        .orElse(null);
  }

  @Override
  public String getStudent(String series, String number) {
    Passport passport = findPassportBySeriesAndNumber(series, number);
    if (passport == null) {
      return "Студента с подобными данными в системе нет!";
    }
    return STUDENTS.get(passport).toString();
  }

  @Override
  public boolean deleteStudent(String series, String number) {
    Passport passport = findPassportBySeriesAndNumber(series, number);
    if (passport == null) {
      return false;
    } else {
      STUDENTS.remove(passport);
      return true;
    }
  }

  @Override
  public boolean saveStudent(String name, String lastName, String series, String number,
      LocalDate birthDate, String birthPlace, Faculty faculty,
      String phoneNumber, String eMail, String address) {

    if (findPassportBySeriesAndNumber(series, number) != null) {
      throw new IllegalArgumentException(
          "Студент с такой серией и номером паспорта уже существует!");
    }

    Passport passport = new Passport(name, lastName, birthDate, birthPlace, series, number);
    Student student = new Student(phoneNumber, eMail, address, faculty);
    STUDENTS.put(passport, student);
    return true;
  }
}