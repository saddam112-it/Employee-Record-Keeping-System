package com.ers;
import java.time.LocalDate;
import java.math.BigDecimal;
public record Employee(long id, String code, String name, String father, String mother,
 String gender, String address, String phone, String email, LocalDate dob,
 String department, String designation, BigDecimal salary, LocalDate joining,
 String photoPath, LocalDate leaving) {}
