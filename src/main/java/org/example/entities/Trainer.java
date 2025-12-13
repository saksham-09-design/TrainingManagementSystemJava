package org.example.entities;

import org.example.interfaces.Identifiable;
import org.example.interfaces.Nameable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Trainer extends Person implements Identifiable<Trainer>, Nameable<Trainer>, Comparable<Trainer> {
    private final HashSet<String> expertise = new HashSet<>();

    public void setExpertise() {
        Scanner sc = new Scanner(System.in);
        System.out.println("----------Enter the Expertise----------");
        System.out.println("----------Input 0 When Done----------");
        String exp;
        do{
            System.out.print("Enter Expertise(0 When Done): ");
            exp = sc.nextLine();
            if(!exp.equalsIgnoreCase("0")) {
                expertise.add(exp);
            }
        } while(!exp.equalsIgnoreCase("0"));
    }

    @Override
    public String toString(){
        String T = "ID = "+this.getId()+"\nName = "+this.getName();
        StringBuilder tk = new StringBuilder();
        for(String tkl: this.expertise){
            tk.append(tkl).append(", ");
        }
        T += "\nExpertise = "+tk;
        return T;
    }

    @Override
    public int searchByName(ArrayList<Trainer> std, String Name){
        boolean isNotFound = true;
        for(Trainer t: std){
            if(t.getName().equalsIgnoreCase(Name)){
                System.out.println("----------Trainer Found----------");
                System.out.println(t);
                isNotFound = false;
                break;
            }
        }
        if(isNotFound){
            return 0;
        }
        return 1;
    }

    @Override
    public int searchById(ArrayList<Trainer> std, int id){
        boolean isNotFound = true;
        for(Trainer t: std){
            if(t.getId()==id){
                System.out.println("----------Trainer Found----------");
                System.out.println(t);
                isNotFound = false;
                break;
            }
        }
        if(isNotFound){
            return 0;
        }
        return 1;
    }

    @Override
    public int compareTo(Trainer o) {
        return Integer.compare(this.getId(),o.getId());
    }
}
