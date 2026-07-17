package ru.system.student.model;

import java.time.LocalDate;

public record Passport(
    String name,
    String lastName,
    LocalDate birthDate,
    String birthPlace,
    String series,
    String number
) {

}