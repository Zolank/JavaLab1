package Mailn;

import java.util.Scanner;
public class Bookstore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите цену книги: ");
        double price = sc.nextDouble();
        System.out.print("Введите количество книг: ");
        int quantity = sc.nextInt();
        System.out.print("Введите скидку (в %): ");
        double discount = sc.nextDouble();

        double total = price * quantity * (1 - discount / 100);
        System.out.println("Итоговая стоимость: $" + total);

        if (total > 100) {
            System.out.println("Вы получаете подарочный купон!");
        }
    }
}
