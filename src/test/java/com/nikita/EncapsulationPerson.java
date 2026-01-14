package test.java.com.nikita;

import com.nikita.person.Person;
import com.nikita.worker.Worker;

import static org.junit.jupiter.api.Assertions.*;

class EncapsulationPerson {
    @org.junit.jupiter.api.Test
    void workerFieldsArePrivate() {
        java.lang.reflect.Field[] fields = Worker.class.getDeclaredFields();
        for (java.lang.reflect.Field f : fields) {
            assertTrue(java.lang.reflect.Modifier.isPrivate(f.getModifiers()),
                    "Поле Worker должно быть private: " + f.getName());
        }
    }

    @org.junit.jupiter.api.Test
    void personFieldsAreNotPublic() {
        java.lang.reflect.Field[] fields = Person.class.getDeclaredFields();
        for (java.lang.reflect.Field f : fields) {
            assertFalse(java.lang.reflect.Modifier.isPublic(f.getModifiers()),
                    "Поле Person не должно быть public: " + f.getName());
        }
    }

    @org.junit.jupiter.api.Test
    void noPublicSetDirectFieldAccess() {
        // Проверка, что нет public полей у Worker (дублирует идею, но часто нравится преподавателям)
        java.lang.reflect.Field[] fields = Worker.class.getFields(); // только public поля (включая унаследованные)
        assertEquals(0, fields.length, "У Worker не должно быть public полей");
    }
}