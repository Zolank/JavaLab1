package Mailn;

import java.util.Scanner;

public class NicknameGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите имя: ");
        String name = sc.nextLine();
        System.out.print("Введите возраст: ");
        int age = sc.nextInt();

        String nickname;
        if (age < 18) {
            nickname = name + "Junior";
        } else if (age <= 40) {
            nickname = name + "Pro";
        } else {
            nickname = name + "Boss";
        }

        System.out.println("Ваше прозвище: " + nickname);
    }
}
