package ru.mirea.task18.opt3;

import java.util.Scanner;

public class Task18_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String input = scanner.next();

        try {
            int number = Integer.parseInt(input);
            System.out.println(2 / number);
        } catch (Exception e) {
            System.out.println("Перехвачено общее исключение: " + e);
        }
    }
}
