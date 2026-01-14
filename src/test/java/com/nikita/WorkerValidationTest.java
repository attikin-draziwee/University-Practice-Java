package test.java.com.nikita;

import com.nikita.worker.StructuralUnit;
import com.nikita.worker.Worker;

import static org.junit.jupiter.api.Assertions.*;

class WorkerValidationTest {

    @org.junit.jupiter.api.Test
    void createsWorkerWithValidData() {
        Worker w = new Worker(
                "Иванов Иван Иванович",
                StructuralUnit.FACULTY,
                "Преподаватель",
                80000,
                "2018"
        );

        assertEquals("Иван", w.getFirstname());
        assertEquals("Иванович", w.getMiddlename());
        assertEquals("Иванов", w.getLastname());
        assertEquals(StructuralUnit.FACULTY, w.getUnit());
        assertTrue(w.getExperience() >= 0);
    }

    @org.junit.jupiter.api.Test
    void rejectsWrongFullNameFormat() {
        assertThrows(IllegalArgumentException.class, () ->
                new Worker("Иванов Иван", StructuralUnit.DEPARTMENT, "Сотрудник", 60000, "2019")
        );
    }

    @org.junit.jupiter.api.Test
    void rejectsBlankPosition() {
        Worker w = new Worker();
        assertThrows(NullPointerException.class, () -> w.setPosition("   "));
    }

    @org.junit.jupiter.api.Test
    void rejectsSalaryBelowMrot() {
        assertThrows(IllegalArgumentException.class, () ->
                new Worker("Иванов Иван Иванович", StructuralUnit.RECTORATE, "Специалист", 20000, "2020")
        );
    }

    @org.junit.jupiter.api.Test
    void rejectsEmploymentYearInFuture() {
        int nextYear = java.time.Year.now().getValue() + 1;

        assertThrows(IllegalArgumentException.class, () ->
                new Worker("Иванов Иван Иванович", StructuralUnit.FILIAL, "Администратор", 60000, String.valueOf(nextYear))
        );
    }

    @org.junit.jupiter.api.Test
    void getExperienceShouldNotThrowForValidWorker() {
        Worker w = new Worker("Иванов Иван Иванович", StructuralUnit.DEPARTMENT, "Сотрудник", 60000, "2021");
        assertDoesNotThrow(w::getExperience);
        assertTrue(w.getExperience() >= 0);
    }
}
