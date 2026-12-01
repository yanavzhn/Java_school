public class Zadanie1 {
    public static void main(String[] args) {
        String name = "Пупкин Пуп Пупкович"; // фио сотрудника
        String position = "Шаурмейкер"; // должность
        int rate = 100; // ставка за смену
        int smena = 20; // количество смен
        int bonus = 500; // премия фиксированная
        int fine = 50; // штраф за 1 сгоревший лаваш
        int count = 100; // кол-во проданной шаурмы

        int baseSalary = smena * rate; // базовая зп
        int finalFine = fine * 6; // итоговый штраф
        int finalSalary = baseSalary - finalFine + bonus; // итоговая зп со штрафом и премией
        int revenue = count * 25; // выручка


        System.out.println("Сотрудник: " + name);
        System.out.println("Должность: " + position);
        System.out.println("Зарплата без премии: " + baseSalary);
        System.out.println("Итоговый штраф: " + finalFine);
        System.out.println("Премия: " + bonus);
        System.out.println("итоговая зарплата: " + finalSalary);
        System.out.println("Выручка за месяц: " + revenue);

    }
}

