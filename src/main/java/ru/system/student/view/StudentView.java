package ru.system.student.view;

import java.time.LocalDate;
import java.util.Scanner;
import ru.system.student.controller.StudentController;
import ru.system.student.dto.DeleteStudentDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;
import ru.system.student.util.DateUtils;
import ru.system.student.validation.StudentValidation;

public class StudentView {

  private final static StudentController studentController = new StudentController();

  public static void runInterface() {
    Scanner scanner = new Scanner(System.in);

    while (true) {
      System.out.println("---------------------------");
      System.out.println("0. Выход");
      System.out.println("1. Найти студента");
      System.out.println("2. Удалить студента");
      System.out.println("3. Добавление студента");

      int choice = readMenuChoice(scanner);
      if (choice < 0 || choice > 3) {
        System.out.println("Введите корректные данные!");
        continue;
      }

      switch (choice) {
        case 0:
          System.out.println("Выход из программы.");
          return;
        case 1:
          String value = getStudent(scanner);
          System.out.println(value);
          break;
        case 2:
          try {
            if (deleteStudent(scanner)) {
              System.out.println("Студент успешно удален!");
            } else {
              System.out.println("Ошибка при удалении студента!");
              System.out.println("Перепроверьте данные!");
            }
          } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
          }
          break;
        case 3:
          try {
            if (saveStudent(scanner)) {
              System.out.println("Студент успешно создан!");
            } else {
              System.out.println("Ошибка при создании студента!");
              System.out.println("Перепроверьте данные!");
            }
          } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
          }
          break;
      }
    }
  }

  private static String readString(Scanner scanner, String prompt) {
    System.out.println(prompt);
    return scanner.nextLine();
  }

  private static String readStringNonEmpty(Scanner scanner, String prompt) {
    while (true) {
      System.out.println(prompt);
      String input = scanner.nextLine();
      if (input != null && !input.trim().isEmpty()) {
        return input.trim();
      }
      System.out.println("Поле не может быть пустым. Пожалуйста, введите значение.");
    }
  }

  private static LocalDate readDate(Scanner scanner, String prompt) {
    while (true) {
      System.out.println(prompt + " (формат yyyy-MM-dd):");
      String input = scanner.nextLine();
      try {
        return DateUtils.formatStringToDate(input);
      } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  private static int readMenuChoice(Scanner scanner) {
    while (true) {
      try {
        String input = scanner.nextLine();
        if (input.trim().isEmpty()) {
          System.out.println("Введите число от 0 до 3.");
          continue;
        }
        return Integer.parseInt(input.trim());
      } catch (NumberFormatException e) {
        System.out.println("Введите число от 0 до 3.");
      }
    }
  }

  private static String getStudent(Scanner scanner) {
    String series = readString(scanner, "Введите серию паспорта:");
    String number = readString(scanner, "Введите номер паспорта:");
    GetStudentDTO getStudentDTO = new GetStudentDTO(series, number);
    return studentController.getStudent(getStudentDTO);
  }

  private static boolean deleteStudent(Scanner scanner) {
    String series = readString(scanner, "Введите серию паспорта:");
    String number = readString(scanner, "Введите номер паспорта:");
    DeleteStudentDTO deleteStudentDTO = new DeleteStudentDTO(series, number);
    return studentController.deleteStudent(deleteStudentDTO);
  }

  private static boolean saveStudent(Scanner scanner) {
    String series = readString(scanner, "Введите серию паспорта:");
    String number = readString(scanner, "Введите номер паспорта:");
    StudentValidation.validatePassport(series, number);

    String address = readStringNonEmpty(scanner, "Введите адрес:");
    String name = readStringNonEmpty(scanner, "Введите имя:");
    String lastName = readStringNonEmpty(scanner, "Введите фамилию:");

    LocalDate birthDate = readDate(scanner, "Введите дату рождения");

    String birthPlace = readStringNonEmpty(scanner, "Введите место рождения:");
    String faculty = readStringNonEmpty(scanner, "Введите факультет:");
    studentController.validateFaculty(faculty);

    String phoneNumber = readStringNonEmpty(scanner, "Введите номер телефона:");
    String eMail = readStringNonEmpty(scanner, "Введите электронную почту:");

    SaveStudentDTO saveStudentDTO =
        new SaveStudentDTO(name, lastName, series, number, birthDate, birthPlace, faculty,
            phoneNumber, eMail, address);
    return studentController.saveStudent(saveStudentDTO);
  }
}