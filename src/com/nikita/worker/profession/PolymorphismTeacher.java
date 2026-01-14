package com.nikita.worker.profession;

import com.nikita.worker.StructuralUnit;
import com.nikita.worker.Worker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PolymorphismTeacher {


    @org.junit.jupiter.api.Test
    void teacherIsAWorker_polymorphismInReference() {
        Worker w = new Teacher(
                "Петров Петр Петрович",
                StructuralUnit.FACULTY,
                "Преподаватель",
                90000,
                "2016",
                "Кафедра ИТ",
                "Java"
        );

        assertTrue(w instanceof Teacher);
        assertTrue(w.getExperience() >= 0);
    }

    @org.junit.jupiter.api.Test
    void teacherValidation_ownFields() {
        Teacher t = new Teacher(
                "Петров Петр Петрович",
                StructuralUnit.FACULTY,
                "Преподаватель",
                90000,
                "2016",
                "Кафедра ИТ",
                "Java"
        );

        assertThrows(NullPointerException.class, () -> t.setSubject("   "));
        assertThrows(NullPointerException.class, () -> t.setDepartmentName(""));
    }

    @org.junit.jupiter.api.Test
    void polymorphismInCollections() {
        java.util.List<Worker> staff = java.util.List.of(
                new Teacher("Петров Петр Петрович", StructuralUnit.FACULTY, "Преподаватель", 90000, "2016", "Кафедра ИТ", "Java"),
                new Worker("Иванов Иван Иванович", StructuralUnit.DEPARTMENT, "Сотрудник", 60000, "2020")
        );

        assertEquals(2, staff.size());
        assertTrue(staff.get(0) instanceof Teacher);
        assertTrue(staff.get(1) instanceof Worker);
    }
}