package application;

import entities.Student;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Student student = new Student();

        student.name = sc.nextLine();
        student.notaA = sc.nextDouble();
        student.notaB = sc.nextDouble();
        student.notaC = sc.nextDouble();
        if (student.grade() >= student.minGrade){
            System.out.printf("FINAL GRADE = %.2f \n", student.grade());
            System.out.println("PASS");
        } else {
            System.out.printf("FINAL GRADE = %.2f \n", student.grade());
            System.out.println("FAILED");
            System.out.printf("MISSING %.2f POINTS", student.pendingGrade());

        }

        sc.close();
    }
}
