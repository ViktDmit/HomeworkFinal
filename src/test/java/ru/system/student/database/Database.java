package ru.system.student.database;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.system.student.model.Faculty;
import ru.system.student.model.Passport;
import ru.system.student.model.Student;

public class Database {

  public final static Map<Passport, Student> STUDENTS = new HashMap<>();

  private final static List<Faculty> FACULTIES =
      List.of(new Faculty("Математический", "+74743334546", "math@mail.ru"),
              new Faculty("Физический", "+74743331111", "phys@mail.ru"),
              new Faculty("Экономический", "+74743332222", "econom@mail.ru"));

}
