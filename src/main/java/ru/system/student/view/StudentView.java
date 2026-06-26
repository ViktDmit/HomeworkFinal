package ru.system.student.view;

import static ru.system.student.util.DateUtils.formatStringToDate;

import java.time.LocalDate;
import java.util.Scanner;
import ru.system.student.controller.StudentController;
import ru.system.student.dto.DeleteStudentDTO;
import ru.system.student.dto.GetStudentDTO;
import ru.system.student.dto.SaveStudentDTO;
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

      int choice;
      try {
        String input = scanner.nextLine();
        choice = Integer.parseInt(input.trim());
      } catch (NumberFormatException e) {
        System.out.println("Введите корректные данные!");
        continue;
      }

      if (choice == 0) {
        System.out.println("Выход из программы.");
        break;
      } else if (choice == 1) {
        String value = getStudent(scanner);
        System.out.println(value);
      } else if (choice == 2) {
        try {
          boolean isDeleted = deleteStudent(scanner);
          if (isDeleted) {
            System.out.println("Студент успешно удален!");
          } else {
            System.out.println("Ошибка при удалении студента!");
            System.out.println("Перепроверьте данные!");
          }
        } catch (IllegalArgumentException e) {
          System.out.println("Ошибка: " + e.getMessage());
        }
      } else if (choice == 3) {
        try {
          boolean isSaved = saveStudent(scanner);
          if (isSaved) {
            System.out.println("Студент успешно создан!");
          } else {
            System.out.println("Ошибка при создании студента!");
            System.out.println("Перепроверьте данные!");
          }
        } catch (IllegalArgumentException e) {
          System.out.println("Ошибка: " + e.getMessage());
        }
      } else {
        System.out.println("Введите корректные данные!");
      }
    }
  }

  private static String getStudent(Scanner scanner) {
    System.out.println("Введите серию паспорта:");
    String series = scanner.nextLine();
    System.out.println("Введите номер паспорта:");
    String number = scanner.nextLine();
    GetStudentDTO getStudentDTO = new GetStudentDTO(series, number);
    return studentController.getStudent(getStudentDTO);
  }

  private static boolean deleteStudent(Scanner scanner) {
    System.out.println("Введите серию паспорта:");
    String series = scanner.nextLine();
    System.out.println("Введите номер паспорта:");
    String number = scanner.nextLine();
    DeleteStudentDTO deleteStudentDTO = new DeleteStudentDTO(series, number);
    return studentController.deleteStudent(deleteStudentDTO);
  }

  private static boolean saveStudent(Scanner scanner) {
    System.out.println("Введите серию паспорта:");
    String series = scanner.nextLine();
    System.out.println("Введите номер паспорта:");
    String number = scanner.nextLine();
    StudentValidation.validatePassport(series, number);
    System.out.println("Введите адрес:");
    String address = scanner.nextLine();
    System.out.println("Введите имя:");
    String name = scanner.nextLine();
    System.out.println("Введите фамилия:");
    String lastName = scanner.nextLine();
    System.out.println("Введите дату рождения(в формате yyyy-MM-dd):");
    String birthDate = scanner.nextLine();
    LocalDate birthDateFormated = formatStringToDate(birthDate);
    System.out.println("Введите место рождения:");
    String birthPlace = scanner.nextLine();
    System.out.println("Введите факультет:");
    String faculty = scanner.nextLine();
    studentController.validateFaculty(faculty);
    System.out.println("Введите номер телефона:");
    String phoneNumber = scanner.nextLine();
    System.out.println("Введите электронную почту:");
    String eMail = scanner.nextLine();

    SaveStudentDTO saveStudentDTO =
        new SaveStudentDTO(name, lastName, series, number, birthDateFormated, birthPlace, faculty,
            phoneNumber, eMail, address);
    return studentController.saveStudent(saveStudentDTO);
  }
}