package com.codegnan.fundamentals;

import java.util.Scanner;

public class Library {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter code and days overdue: ");
        int code = sc.nextInt();
        int days = sc.nextInt();
        int fine = 0;
        switch (code) {
            case 1:
                fine = days * 1;
                System.out.println(fine);
                break;
            case 2:
                fine = days * 2;
                System.out.println(fine);
                break;
            case 3:
                fine = days * 5;
                System.out.println(fine);
                break;
            default:
                System.out.println("Invalid Code");
        }
        sc.close();
	}
}
