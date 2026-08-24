package com.mycompany.medicare;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HLELOLWENKOSI
 */
public class Inpatient extends patientManagement {
    private int WardNumber;
    
    
    public Inpatient(String patientId, String firstName,String lastName,int Age,genderCode gender,String medicalCondition,int WardNumber,int BedNo){
        super( patientId,firstName,lastName, Age, gender, PatientCatergory.INPATIENT,medicalCondition);
        
        this.WardNumber=WardNumber;
        this.bedNo=BedNo;
     }
    public int getWardNo(){return WardNumber;}
    public int getBedNumber(){return bedNo;}
    
    @Override
    public String toString() {
       return super.toString()+ "Ward: "+ WardNumber;
        
    }
}

