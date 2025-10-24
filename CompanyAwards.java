package com.codegnan.fundamentals;

import java.util.Scanner;

public class CompanyAwards {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter role code and salary: ");
        int code = sc.nextInt();
        int salary = sc.nextInt();
        double bonus;
        switch (code) {
            case 1:
                bonus = salary * 0.10;
                System.out.println((int) bonus);
                break;
            case 2:
                bonus = salary * 0.05;
                System.out.println((int) bonus);
                break;
            case 3:
                bonus = 500;
                System.out.println((int) bonus);
                break;
            default:
                System.out.println("Invalid Role");
        }
        sc.close();
	}
}
