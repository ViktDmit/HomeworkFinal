package ru.system.student.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtils {

  private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

  public static LocalDate formatStringToDate(String date) {
    try {
      return LocalDate.parse(date, DATE_FORMATTER);
    } catch (DateTimeParseException e) {
      throw new IllegalArgumentException("Некорректный формат даты. Ожидается yyyy-MM-dd", e);
    }
  }
}