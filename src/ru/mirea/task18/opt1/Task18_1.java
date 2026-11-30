package ru.mirea.task18.opt1;

public class Task18_1 {
    public void divideIntegers() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Попытка деления на ноль: " + e.getMessage());
        }
    }

    public void divideDoubles() {
        System.out.println(2.0 / 0.0);
    }

    public static void main(String[] args) {
        Task18_1 task = new Task18_1();
        task.divideIntegers();
        task.divideDoubles();
    }
}
