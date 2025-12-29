package com.hospitalManagment;

import com.hospitalManagment.Model.User;
import com.hospitalManagment.Operations.Patient;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Patient Details :)");
        String Name = input.next();
        System.out.println("Enter Patient Age :)");
        int Age = input.nextInt();
        System.out.println("Enter Patient Gender :)");
        String Gender = input.next();

 


        User p = new User(Name,Age,Gender);
        Patient p1 = new Patient();
        p1.AddPatient(p);

    }
}
