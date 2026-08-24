package com.mycompany.medicare;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author HLELOLWENKOSI
 */
public class wardManagement {

    private static final int Rows = 4;
    private static final int Cols = 5;
    private BedManagement[][] beds;
    private int bedNo;

    public wardManagement() {
        beds = new BedManagement[Rows][Cols];
        int currentBedNo = 1;
        for (int row = 0; row < Rows; row++) {
            for (int col = 0; col < Cols; col++) {
                beds[row][col] = new BedManagement(currentBedNo);
                currentBedNo++;
            }
        }
    }
//the full wardlayout onn a table 
    public void wardLayout() {
        System.out.println("wardLayout");
        for (int row = 0; row < Rows; row++) {
            for (int col = 0; col < Cols; col++) {
                BedManagement bed = beds[row][col];
                String pointer = bed.isOccupied() ? bed.getBedNumbers() + "(O)" : bed.getBedNumbers();
                System.out.print(pointer + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }
//the complete ward 

    public void Availablebeds() {
        System.out.println("\navailable beds");
        boolean freeBed = false;
        int count = 0;
        for (int row = 0; row < Rows; row++) {
            for (int col = 0; col < Cols; col++) {
                BedManagement bed = beds[row][col];
                if (!bed.isOccupied()) {
                    System.out.print(bed.getBedNumbers() + "\t");
                    freeBed = true;
                    count++;
                    if (count % Cols == 0) {
                        System.out.println();
                    }
                }
            }
        }
        System.out.println();
        if (!freeBed) {
            System.out.println("no beds availble");
        }
    }
//preventing bed allocation if theres no free beds

    public boolean isWardFull() {
        for (int row = 0; row < Rows; row++) {
            for (int col = 0; col < Cols; col++) {
                if (!beds[row][col].isOccupied()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void UnavailbleBeds() {
        System.out.println("********occupied beds******");
        boolean unavailblebeds = false;
        int count = 0;
        for (int row = 0; row < Rows; row++) {
            for (int col = 0; col < Cols; col++) {
                BedManagement bed = beds[row][col];
                if (bed.isOccupied()) {
                    System.out.println(bed.getBedNo());
                    unavailblebeds = true;
                    count++;
                    if (count % Cols == 0) {
                        System.out.println();
                    }
                }
            }
        }
        System.out.println();
        if (!unavailblebeds) {
            System.out.println("no beds currently occupied");
        }
    }
//counting beds with inpatients
    public int countOccupiedBeds() {
        int count = 0;
        for (int row = 0; row < Rows; row++) {
            for (int col = 0; col < Cols; col++) {
                if (beds[row][col].isOccupied()) {
                    count++;

                }
            }
        }
        return count;
    }
//allocating a bed
    private BedManagement findByNumber(int bedNo) {
        for (int row = 0; row < Rows; row++) {
            for (int col = 0; col < Cols; col++) {
                if (beds[row][col].getBedNo() == bedNo) {
                    return beds[row][col];
                }
            }
        }
        return null;
    }//allocating a bed to inpatient

    public boolean allocateBed(int bedNo, String patientId) {
        if (isWardFull()) {
            System.out.println("no beds avaible at the moment");
            return false;
        }
        BedManagement bed = findByNumber(bedNo);
        if (bed == null) {
            System.out.println("invalid bed number, must be between 1 and" + (Rows * Cols));
            return false;
        }
        if (bed.isOccupied()) {
            System.out.println("bed+" + bed.getBedNo() + "is occupied");
            return false;
        }
        bed.occupy(patientId);
        System.out.println("bed:" + bed.getBedNumbers() + "allocated to patient" + patientId);
        return true;
    }
//releasing a bed when a patient is out

    public void dischargeById(String patientId) {
        for (int row = 0; row < Rows; row++) {
            for (int col = 0; col < Rows; col++) {
                BedManagement bed = beds[row][col];
                if (bed.isOccupied() && bed.getPatientId().equals(patientId)) {
                    bed.vacated();
                    System.out.println("bed :" + bed.getBedNumbers() + "is now avaible");
                    return;
                }
            }
        }
        System.out.println("no bed allocated to this client");
    }
//this the ward occupancy percentage in reports
    public double getOccupancyPercentage() {
        int totalBeds = Rows * Cols;
        int occupied = countOccupiedBeds();
        return ((double) occupied / totalBeds) * 100;
    }
}
