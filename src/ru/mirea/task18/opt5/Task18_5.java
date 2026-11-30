package ru.mirea.task18.opt5;

public class Task18_5 {
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        System.out.println("данные для " + key);
    }

    public static void main(String[] args) {
        Task18_5 task = new Task18_5();
        try {
            task.getDetails(null);
        } catch (NullPointerException e) {
            System.out.println("Исключение: " + e.getMessage());
        }
        task.getDetails("ключ");
    }
}
