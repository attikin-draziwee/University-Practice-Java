package com.nikita.main;

import com.nikita.worker.Worker;
import com.nikita.worker.StructuralUnit;

import java.time.DateTimeException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Данная программа запускает цикл по добавлению работников в общую базу данных,
 * представленных в виде ArrayList<Worker>.
 * Для начала вводим кол-во записей в базу данных, и далее каждый пункт.
 * После заполнения всех работников, необходимо ввести сортировку по сотрудникам,
 * чей стаж выше заданного вами.
 */
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int records;

        System.out.printf("%1$s База данных сотрудников компании Университета «Синергия» %1$s\n", "=".repeat(5));

        System.out.print("Введите кол-во записей, которое хотите ввести: ");
        records = Integer.parseInt(in.nextLine().trim());

        if (records <= 0) {
            throw new IllegalArgumentException("❌ Неверное количество записей (0 или меньше)");
        }

        // Выделение в ячейках памяти место под переменные
        ArrayList<Worker> universityWorkers = new ArrayList<>(records + 1);
        List<Worker> filtered;
        int minExperience;
        universityWorkers.add(new Worker());

        String[] fullname;
        StructuralUnit unit;
        double salary;
        String employmentYear;

        for (int i = 0; i < records; i++) {
            try {
                System.out.printf("%s\n", "▬".repeat(10));

                System.out.print(" ▶ \uD83D\uDC68\u200D\uD83D\uDCBC Введите Фамилию, Имя, Отчество (на одной строке): ");
                fullname = in.nextLine().trim().split("\\s+");
                System.out.flush();

                System.out.println(" ▶ \uD83C\uDFE2 Введите Структурное Подразделение. Список:\n[Ректорат, Факультет, Департамент, Филиал]");
                unit = StructuralUnit.fromString(in.nextLine().trim());

                System.out.print(" ▶ \uD83D\uDCBC Введите занимаемую должность: ");
                String position = in.nextLine().trim();
                System.out.flush();

                System.out.print(" ▶ \uD83D\uDCB5 Введите оклад сотрудника: ");
                salary = Double.parseDouble(in.nextLine().trim());
                System.out.flush();

                System.out.print(" ▶ ⏱️ Введите год зачисления сотрудника: ");
                employmentYear = in.nextLine().trim();
                System.out.flush();

                universityWorkers.add(new Worker(
                   fullname, unit, position, salary, employmentYear
                ));

                System.out.println("\uD83D\uDC4F Отлично! Сотрудник добавлен в базу данных.");

                System.out.printf("%s\n", "▬".repeat(10));
            } catch (IllegalArgumentException e) {
                System.err.printf("❌ Ошибка: %s\nПробуем еще раз.\n", e);
                i--;
            } catch (DateTimeException dt) {
                System.err.printf("❌ Ошибка с указанием даты: %s\nПробуем еще раз.\n", dt);
            }
        }
        System.out.println("\nОтлично! Мы закончили заполнение базы данных.");
        System.out.print("Введите выборку по стажу (какие сотрудники превышают этот срок): ");
        minExperience = Integer.parseInt(in.nextLine());

        filtered = universityWorkers.stream().filter(worker -> worker.getExperience() > minExperience).toList();

        if (filtered.isEmpty()) {
            System.out.println("Сотрудника превышающий данный стаж не найден.");
        } else {
            filtered.forEach(System.out::println);
        }

        in.close();
    }
}