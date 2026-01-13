package org.course.accesslogparser;

import java.util.Scanner;

public class AccessLogParserApplication {

    public static void main(String[] args) {

        System.out.println("Введите первое число: ");
        int firstNumber = new Scanner(System.in).nextInt();

        System.out.println("Введите второе число: ");
        int secondNumber = new Scanner(System.in).nextInt();


        int addition = firstNumber + secondNumber;
        System.out.println("Сумма чисел: " + addition);

        int subtraction = firstNumber - secondNumber;
        System.out.println("Разность чисел: " + subtraction);

        int multiplication = firstNumber * secondNumber;
        System.out.println("Произведение чисел: " + multiplication);

        double division = (double) firstNumber / secondNumber;
        System.out.println("Частное чисел: " + division);

    }
}
