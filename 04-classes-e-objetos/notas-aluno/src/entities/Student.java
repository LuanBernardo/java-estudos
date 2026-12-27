package entities;

public class Student {
    public String name;
    public double notaA;
    public double notaB;
    public double notaC;
    public double minGrade = 60.00;
    public double grade(){
        return notaA+notaB+notaC;
    }

    public double pendingGrade(){
        return minGrade - (notaA+notaB+notaC);
    }


}
