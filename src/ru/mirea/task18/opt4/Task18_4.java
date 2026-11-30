package ru.mirea.task18.opt4;

import java.util.Scanner;

public class Task18_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String input = scanner.next();

        try {
            int number = Integer.parseInt(input);
            System.out.println(2 / number);
        } catch (NumberFormatException e) {
            System.out.println("Введено не целое число: " + input);
        } catch (ArithmeticException e) {
            System.out.println("На ноль делить нельзя");
        } finally {
            System.out.println("Блок finally выполнен");
        }
    }
}
