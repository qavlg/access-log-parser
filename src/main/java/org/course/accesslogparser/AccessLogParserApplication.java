package org.course.accesslogparser;

import java.util.Scanner;

public class AccessLogParserApplication {

    public static void main(String[] args) {

        System.out.println("Введите текст и нажмите <Enter>: ");

        String text = new Scanner(System.in).nextLine();

        System.out.println("Длина текста: " + text.length());

    }
}
