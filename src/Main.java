//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//Task 1
        System.out.println("Task 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Целое число " + i);
        }
        //Task 2
        System.out.println("Task 2");
        for (int s = 10; s >= 1; s--) {
            System.out.println("Целое число " + s);
        }
        //Task 3
        System.out.println("Task 3");
        for (int f = 0; f <= 17; f = f + 2) {
            System.out.println("Чётное число " + f);
        }
        //Task 4
        System.out.println("Task 4");
        for (int x = 10; x >= -10; x = x - 1) {
            System.out.println("Число " + x);
        }
        //Задача 5
        System.out.println("Задача 5");
        int year = 1904;
        for (; year <= 2096; year = year + 4) {
            System.out.println(year + " год является високосным");
        }
        //Task 6
        System.out.println("Task 6");
        for (int r = 7; r <= 98; r = r + 7) {
            System.out.println("Число " + r);
        }
        //Task 7
        System.out.println("Task 7");
        for (int t = 1; t <= 512; t = t * 2) {
            System.out.println("Число " + t);
        }
        //Task 8, 9
        System.out.println("Task 8, 9");
        int money = 29000;
        double total = 0;
        for (int g = 1; g <= 12; g++) {
            total = total + total * 0.13;
            total = total + money;
            System.out.println("Месяц " + g + " сумма накоплений равна " + total + " рублей");
        }
        //Task 10
        System.out.println("Task 10");
        int number = 5;
        for (int j = 1; j <= 10; j++) {
            System.out.println(number + " * " + j + " = " + number * j);
        }
    }
}