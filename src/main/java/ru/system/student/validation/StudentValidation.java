package ru.system.student.validation;

public class StudentValidation {

  public static final int SERIES_LENGTH = 4;
  public static final int NUMBER_LENGTH = 6;

  public static void validatePassport(String series, String number) {
    if (series == null || series.length() != SERIES_LENGTH) {
      throw new IllegalArgumentException("Введите корректную серию паспорта (должна содержать "
          + SERIES_LENGTH + " символа)!");
    }
    if (number == null || number.length() != NUMBER_LENGTH) {
      throw new IllegalArgumentException("Введите корректный номер паспорта (должен содержать "
          + NUMBER_LENGTH + " символов)!");
    }
  }
}