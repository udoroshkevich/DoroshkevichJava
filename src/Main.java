package JavaTest;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Введите первое число (a): ");
        int a = scan.nextInt();

        System.out.print("Введите второе число (b): ");
        int b = scan.nextInt();

        if(a < b) {
            System.out.println("a < b");}
        else if(a > b) {
            System.out.println("a > b");}
        else  {
            System.out.println("a = b");}


        int res1 = a + b;
        int res2 = a - b;
        int res3 = a * b;
        int res4 = a / b;


        System.out.println("Результат сложения: ");
        System.out.println(res1 + "\n" );
        System.out.println("Результат вычитания: ");
        System.out.println(res2 + "\n" );
        System.out.println("Результат умножения: ");
        System.out.println(res3 + "\n" );
        System.out.println("Результат деления: ");
        System.out.println(res4 + "\n" );
    }
}

