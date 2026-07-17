package ru.system.student.model;

public record Student(
    String phoneNumber,
    String eMail,
    String address,
    Faculty faculty
) {

}