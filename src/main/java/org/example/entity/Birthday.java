package org.example.entity;

import java.time.LocalDate;

public record Birthday(LocalDate birthday) {
    public long getAge(){
        return LocalDate.now().getYear() - birthday.getYear();
    }
}
