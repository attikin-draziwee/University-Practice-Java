package com.nikita.worker.profession;

import com.nikita.worker.StructuralUnit;
import com.nikita.worker.Worker;

/**
 * Teacher — частный случай работника: преподаватель.
 *
 */
public class Teacher extends Worker {
    /**
     * Название кафедры. Может быть кафедра "Иностранных языков", "Киберспорта" и т.п.
     */
    String departmentName;

    /**
     * Название предмета: Английский, Golang, Python
     */
    String subject;

    public Teacher(String fullName, StructuralUnit unit, String position, double salary, String employmentYear, String departmentName, String subject) {
        super(fullName, unit, position, salary, employmentYear);
        this.setDepartmentName(departmentName);
        this.setSubject(subject);
    }

    /**
     * Метод в качестве примера для симуляции работы учителя.
     * Выводит сообщение с именем группы, информацию о преподавателе.
     * @param groupName
     */
    public void conductLesson(String groupName) {
        System.out.printf("В группе %s был проведён урок %s. Преподаватель %s %c.%c.",
                groupName,
                this.getSubject(),
                this.getLastname(),
                this.getFirstname().charAt(0),
                this.getMiddlename().charAt(0)
        );
    }

    // Getter & Setter

    public String getDepartmentName() {
        return departmentName;
    }
    public void setDepartmentName(String departmentName) throws NullPointerException {
        if (departmentName == null || departmentName.isBlank()) {
            throw new NullPointerException("Отсутствует значение Кафедры");
        }
        this.departmentName = departmentName;
    }

    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) throws NullPointerException {
        if (subject == null || subject.isBlank()) {
            throw new NullPointerException("Отсутствует значение названия Предмета");
        }
        this.subject = subject;
    }
}
