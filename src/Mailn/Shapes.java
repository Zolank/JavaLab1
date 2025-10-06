package Mailn;

public class Shapes {
    public static void printSquare(int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void printOval(int width, int height) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                double dx = j - width / 2.0;
                double dy = i - height / 2.0;
                if ((dx*dx)/(width*width/4.0) + (dy*dy)/(height*height/4.0) <= 1.0) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void printArrow(int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= i; j++) System.out.print("*");
            System.out.println();
        }
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size; j++) System.out.print("*");
            System.out.println();
        }
    }

    public static void printDiamond(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) System.out.print(" ");
            for (int j = 1; j <= 2*i - 1; j++) System.out.print("*");
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) System.out.print(" ");
            for (int j = 1; j <= 2*i - 1; j++) System.out.print("*");
            System.out.println();
        }
    }
}