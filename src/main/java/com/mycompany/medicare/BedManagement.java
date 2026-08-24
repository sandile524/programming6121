package com.mycompany.medicare;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author HLELOLWENKOSI
 */
public class BedManagement {
  private int bedNo;
private boolean occupied;
private String patientId;
public BedManagement(int bedNo){
    this.bedNo = bedNo;
    this.occupied=false;
    this.patientId=null;
}
public int getBedNo(){
    return bedNo;}
public boolean isOccupied(){
    return occupied;}
public String getPatientId(){
    return patientId;}
public String getBedNumbers(){
    return String.format("B%02d", bedNo);}
public void occupy(String patientId){
    this.occupied=true;
    this.patientId=patientId;
}
public void vacated(){
    this.occupied=false;
    this.patientId=null;
}  
}
