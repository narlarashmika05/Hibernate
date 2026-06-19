package com.example.studentmgt;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc=new Scanner(System.in);
        StudentDAO dao=new StudentDAO();
        Student s=new Student();
        System.out.println("Enter Student ID:");
        s.setStudentId(sc.nextInt());
        sc.nextLine();
        System.out.println("Enter Student Name:");
        s.setStudentName(sc.next());
        sc.nextLine();
        System.out.println("Enter Email:");
        s.setEmail(sc.next());
        sc.nextLine();
        System.out.println("Enter Course:");
        s.setCourse(sc.next());
        sc.nextLine();
        System.out.println("Enter Student Age:");
        s.setAge(sc.nextInt());
        sc.nextLine();
        dao.insert(s);
        System.out.println("Product Inserted Successfully");
        sc.close();
    }
}
