package Mailn;

import java.util.Scanner;

public class TimeConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите количество минут за компьютером: ");
        int minutes = sc.nextInt();

        int days = minutes / (60 * 24);
        int hours = (minutes % (60 * 24)) / 60;

        System.out.println("Вы провели за компьютером: " + days + " дней и " + hours + " часов.");

        if (minutes < 120) {
            System.out.println("Неплохо, но можно ещё поработать");
        } else if (minutes <= 300) {
            System.out.println("Хороший рабочий день");
        } else {
            System.out.println("Сделай перерыв, хватит кодить!");
        }
    }
}
