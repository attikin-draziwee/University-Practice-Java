package com.nikita.worker;

import com.nikita.person.Person;

import java.time.DateTimeException;
import java.time.Year;

/**
 * Worker — сотрудник Университета «Синергия».
 * Хранит кадровые данные и умеет вычислять стаж.
 */
public class Worker extends Person {
    private StructuralUnit unit;
    private String position;
    private double salary;
    private Year employmentYear;

    public Worker() {
        this(
                "Иван",
                "Иванов",
                "Иванович",
                StructuralUnit.RECTORATE,
                "Директор",
                100_000,
                Year.now()
        );
    }

    public Worker(String fullName, StructuralUnit unit, String position, double salary, String employmentYear) {
        this(parseFullName(fullName), unit, position, salary, employmentYear);
    }

    public Worker(String[] fullName, StructuralUnit unit, String position, double salary, String employmentYear) {
        this(fullName[0], fullName[1], fullName[2], unit, position, salary, parseEmploymentYear(employmentYear));
    }

    public Worker(String lastname, String firstname, String middlename, StructuralUnit unit, String position, double salary, Year employmentYear) {
        super(lastname, firstname, middlename);
        this.setUnit(unit);
        this.setPosition(position);
        this.setSalary(salary);
        this.setEmploymentYear(employmentYear);
    }

    /**
     * Парсинг из строки в Год (java.time.Year) с дополнительной валидацией
     * @param value String
     * @return java.time.Year
     * @throws DateTimeException
     * @throws IllegalArgumentException
     */
    private static Year parseEmploymentYear(String value) throws DateTimeException, IllegalArgumentException {
        Year year = Year.parse(value);
        if (year.isBefore(Year.now().minusYears(100))) {
            throw new IllegalArgumentException("Неверная дата, он живёт больше века и все еще работает?");
        }
        if (year.isAfter(Year.now())) {
            throw new IllegalArgumentException("Сотрудник не может быть нанятым в будущем");
        }
        return year;
    }

    /**
     * Получение опыта в целочисленных значениях, также дополнительная проверка на отсутствии значения
     * @return experience int
     * @throws NullPointerException
     */
    public int getExperience() throws NullPointerException {
        if (this.employmentYear == null) {
            throw new NullPointerException("Отсутствует год приема на работу");
        }
        return Year.now().getValue() - this.employmentYear.getValue();
    }

    @Override
    public String toString() {
        return "Worker{" +
                "firstname='" + this.getFirstname() + '\'' +
                ", middlename='" + this.getMiddlename() + '\'' +
                ", lastname='" + this.getLastname() + '\'' +
                ", unit=" + this.getUnit() +
                ", position='" + this.getPosition() + '\'' +
                ", salary=" + this.getSalary() +
                ", employmentYear=" + this.getEmploymentYear() +
                '}';
    }

    // Getters & Setters

    public String getPosition() {
        return position;
    }
    public void setPosition(String position) throws NullPointerException {
        if (position == null || position.isBlank()) {
            throw new NullPointerException("Отсутствует значение Должности");
        }
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) throws IllegalArgumentException {
        if (salary < 0) {
            throw new IllegalArgumentException("Зарплата не может быть отрицательной");
        }
        if (salary <= 27_093) {
            throw new IllegalArgumentException("Зарплата не может быть ниже МРОТ РФ (на 2026 это 27 093 ₽)");
        }
        this.salary = salary;
    }

    public StructuralUnit getUnit() {
        return unit;
    }
    public void setUnit(StructuralUnit unit) throws NullPointerException {
        if (unit == null) throw new NullPointerException("Подразделение не может быть пустым");
        this.unit = unit;
    }
    public void setUnit(String unit) throws IllegalArgumentException {
        this.unit = StructuralUnit.fromString(unit);
    }

    public Year getEmploymentYear() {
        return employmentYear;
    }
    public void setEmploymentYear(Year employmentYear) throws NullPointerException{
        if (employmentYear == null) throw new NullPointerException("Год приема не может быть пустым");
        this.employmentYear = employmentYear;
    }
    public void setEmploymentYear(String employmentYear) throws DateTimeException, IllegalArgumentException {
        this.employmentYear = Worker.parseEmploymentYear(employmentYear);
    }
}
