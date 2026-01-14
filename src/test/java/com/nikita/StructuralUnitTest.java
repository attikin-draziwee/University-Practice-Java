package test.java.com.nikita;

import com.nikita.worker.StructuralUnit;
import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;

class StructuralUnitTest {

    @org.junit.jupiter.api.Test
    void parsesRussianValues() {
        Assertions.assertEquals(StructuralUnit.RECTORATE, StructuralUnit.fromString("ректорат"));
        assertEquals(StructuralUnit.FACULTY, StructuralUnit.fromString("ФАКУЛЬТЕТ"));
        assertEquals(StructuralUnit.DEPARTMENT, StructuralUnit.fromString("департамент"));
        assertEquals(StructuralUnit.FILIAL, StructuralUnit.fromString("филиал"));
    }

    @org.junit.jupiter.api.Test
    void parsesEnglishValues() {
        assertEquals(StructuralUnit.FACULTY, StructuralUnit.fromString("faculty"));
        assertEquals(StructuralUnit.RECTORATE, StructuralUnit.fromString("rectorate"));
        assertEquals(StructuralUnit.DEPARTMENT, StructuralUnit.fromString("department"));
        assertEquals(StructuralUnit.FILIAL, StructuralUnit.fromString("filial"));
    }

    @org.junit.jupiter.api.Test
    void rejectsUnknownValue() {
        assertThrows(IllegalArgumentException.class, () -> StructuralUnit.fromString("кафедра"));
        assertThrows(IllegalArgumentException.class, () -> StructuralUnit.fromString("unknown"));
    }

    @org.junit.jupiter.api.Test
    void toStringIsHumanReadable() {
        assertEquals("Ректорат", StructuralUnit.RECTORATE.toString());
        assertEquals("Факультет", StructuralUnit.FACULTY.toString());
        assertEquals("Департамент", StructuralUnit.DEPARTMENT.toString());
        assertEquals("Филиал", StructuralUnit.FILIAL.toString());
    }
}
