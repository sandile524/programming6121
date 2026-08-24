package com.mycompany.medicare;

import java.util.ArrayList;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HLELOLWENKOSI
 */
public class Reports {
  public void displayRegistredP(ArrayList<patientManagement> registeredPatients){
      if(registeredPatients.isEmpty()){
          System.out.println("no patients registered yet");
          return;
      }
      System.out.println("****registred patients*****");
   
  for (patientManagement pp : registeredPatients){
      System.out.println(pp);
  }
  
}
    public void displayAvailableBeds(wardManagement ward){
       ward.Availablebeds();
    }
    public void displayOccupiedBeds(wardManagement ward){
        ward.UnavailbleBeds();
       }
    public void DisplayTotalregisterpatients(ArrayList<patientManagement> registeredPatients){
        System.out.println("number of registred patients:"+ registeredPatients.size());
    }
    public void countOccupiedBeds(wardManagement ward){
        System.out.println("Total occupied beds :" + ward.countOccupiedBeds());
    }
    public void displayOccupancyPercentage(wardManagement ward) {
    System.out.printf("Ward occupancy: %.1f%%%n", ward.getOccupancyPercentage());
}
 //sorting by idPatients name and surname

    public void SortBySurname(ArrayList<patientManagement> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                String currentSurname = list.get(j).getlastName();
                String nextSurname = list.get(j + 1).getlastName();
                if (currentSurname.compareTo(nextSurname) > 0) {
                    patientManagement temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        System.out.println("Patients sorted by surname");
    }

    public void SortById(ArrayList<patientManagement> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                String currentId = list.get(j).getPatientId();
                String nextId = list.get(j + 1).getPatientId();
                if (currentId.compareTo(nextId) > 0) {
                    patientManagement temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        System.out.println("Patients sorted by Patient ID");
    }
}

