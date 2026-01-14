package com.nikita.worker;

/**
 * Перечисление Структурных Подразделений, описанных в кейс-задаче №2
 * Возможные варианты: [RECTORATE, FACULTY, DEPARTMENT, FILIAL]
 */
public enum StructuralUnit {
    RECTORATE,
    FACULTY,
    DEPARTMENT,
    FILIAL;

    /**
     * Конвертация из строкового значения в Enum для более устойчивого кода
     * Реализована конвертация русскоязычных слов.
     * @param value StructuralUnit
     * @return StructuralUnit
     * @throws IllegalArgumentException
     */
    public static StructuralUnit fromString(String value) throws IllegalArgumentException {
        return switch (value.toLowerCase()) {
            case "ректорат", "rectorate" -> StructuralUnit.RECTORATE;
            case "факультет", "faculty" -> StructuralUnit.FACULTY;
            case "департамент", "department" -> StructuralUnit.DEPARTMENT;
            case "филиал", "filial" -> StructuralUnit.FILIAL;
            default ->
                    throw new IllegalArgumentException("Значение value должно быть 'факультет' ил 'faculty', и т.д.");
        };
    }

    @Override
    public String toString() {
        return switch (this) {
            case FILIAL -> "Филиал";
            case FACULTY -> "Факультет";
            case DEPARTMENT -> "Департамент";
            case RECTORATE -> "Ректорат";
        };
    }
}
