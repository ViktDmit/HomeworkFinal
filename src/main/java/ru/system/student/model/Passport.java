package ru.system.student.model;

import java.time.LocalDate;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Passport {

  private String name;
  private String lastName;
  private LocalDate birthDate;
  private String birthPlace;
  private String series;
  private String number;

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Passport passport = (Passport) o;
    return Objects.equals(name, passport.name) && Objects.equals(lastName,
        passport.lastName) && Objects.equals(birthDate, passport.birthDate)
        && Objects.equals(birthPlace, passport.birthPlace) && Objects.equals(
        series, passport.series) && Objects.equals(number, passport.number);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, lastName, birthDate, birthPlace, series, number);
  }
}
