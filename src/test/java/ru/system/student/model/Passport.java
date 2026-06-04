package ru.system.student.model;

import java.time.LocalDate;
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



}
