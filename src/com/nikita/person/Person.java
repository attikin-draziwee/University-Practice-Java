package com.nikita.person;

/**
 * Базовая сущность "Person": хранит ФИО и выполняет базовую валидацию над этими данными.
 * Реализована функция parseFullName()
 */
public class Person {
    protected String firstname;
    protected String middlename;
    protected String lastname;

    public Person() {
        this.setLastname("Иванов");
        this.setFirstname("Иван");
        this.setMiddlename("Иванович");
    }

    public Person(String fullName) {
        this(parseFullName(fullName));
    }

    public Person(String[] fullName) {
        this(fullName[0], fullName[1], fullName[2] );
    }

    public Person(String lastname, String firstname, String middlename) {
        setLastname(lastname);
        setFirstname(firstname);
        setMiddlename(middlename);
    }

    public String getFirstname() {
        return firstname;
    }
    public void setFirstname(String firstname) throws NullPointerException {
        if (firstname == null || firstname.isBlank()) {
            throw new NullPointerException("Отсутствует значение для Имени");
        }
        this.firstname = firstname;
    }

    public String getMiddlename() {
        return middlename;
    }
    public void setMiddlename(String middlename) throws NullPointerException {
        if (middlename == null || middlename.isBlank()) {
            throw new NullPointerException("Отсутствует значение для Отчества");
        }
        this.middlename = middlename;
    }

    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) throws NullPointerException {
        if ( lastname == null || lastname.isBlank()) {
            throw new NullPointerException("Отсутствует значение для Фамилии");
        }
        this.lastname = lastname;
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstname='" + this.getFirstname() + '\'' +
                ", middlename='" + this.getMiddlename() + '\'' +
                ", lastname='" + this.getLastname() + '\'' +
                '}';
    }

    /**
     * Статический метод parseFullName позволяет приобразовать строку формата "Фамилия Имя Отчество"
     * с зафиксированными местом в массив ["LastName", "FirstName", "MiddleName"]
     * Использовать могут только наследники и сам этот класс.
     * @example parseFullName("Иванов Иван Иванович") -> ["Иванов", "Иван", "Иванович"]
     * @param fullName String
     * @return String[]
     * @throws IllegalArgumentException
     * @throws NullPointerException
     */
    protected static String[] parseFullName(String fullName) throws IllegalArgumentException, NullPointerException {
        if (fullName == null || fullName.isBlank()) {
            throw new NullPointerException("ФИО не может быть пустым");
        }
        String[] name = fullName.trim().split("\\s+");
        if (name.length != 3) {
            throw new IllegalArgumentException("fullName должно быть ввиде: \"Иванов Иван Иванович\"");
        }
        return name;
    }
}
