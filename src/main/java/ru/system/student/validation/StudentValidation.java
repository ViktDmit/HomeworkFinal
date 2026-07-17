package ru.system.student.validation;

import java.util.regex.Pattern;

public class StudentValidation {

  private static final Pattern SERIES_PATTERN = Pattern.compile("^[0-9]{4}$");
  private static final Pattern NUMBER_PATTERN = Pattern.compile("^[0-9]{6}$");

  public static void validatePassport(String series, String number) {
    if (series == null || !SERIES_PATTERN.matcher(series.trim()).matches()) {
      throw new IllegalArgumentException("Введите корректную серию паспорта (4 цифры)!");
    }
    if (number == null || !NUMBER_PATTERN.matcher(number.trim()).matches()) {
      throw new IllegalArgumentException("Введите корректный номер паспорта (6 цифр)!");
    }
  }
}