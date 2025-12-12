package org.example.entities;

import java.util.Scanner;

public class Person {
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    public void setId() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the ID: ");
        this.id = sc.nextInt();
        sc.nextLine();
    }

    public String getName() {
        return name;
    }

    public void setName() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Name: ");
        this.name = sc.nextLine();
    }
}