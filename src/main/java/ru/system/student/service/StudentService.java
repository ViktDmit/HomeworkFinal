package ru.system.student.service;

import java.time.LocalDate;
import ru.system.student.model.Faculty;

public interface StudentService {

  String getStudent(String series, String number);

  boolean deleteStudent(String series, String number);

  boolean saveStudent(String name, String lastName, String series, String number,
      LocalDate birthDate, String birthPlace, Faculty facultyName,
      String phoneNumber, String eMail, String address);

}
