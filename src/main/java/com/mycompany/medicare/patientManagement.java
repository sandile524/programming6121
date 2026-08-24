package com.mycompany.medicare;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HLELOLWENKOSI
 */
//  THIS IS THE PATIENT CLASS I JUST NAMED IT PATIENTMANAGEMENT AS THAT IS ITS FUNCTION
public class patientManagement {
  protected  String patientId;
  protected  String firstName;
  protected String lastName;
  protected int Age;
  protected  genderCode gender;
    protected String medicalCondition;
   protected  PatientCatergory catergory;
   protected Integer bedNo;
   //declaring the two patients.
public enum PatientCatergory{ INPATIENT,OUTPATIENT,EMERGENCY}
public enum genderCode{Male,Female}
//my constructor
public patientManagement(String patientId, String firstName,String lastName,int Age,genderCode gender,PatientCatergory catergory,String medicalCondition){
    this.patientId=patientId;
    this.firstName=firstName;
    this.lastName=lastName;
    this.Age=Age;
    this.gender=gender;
    this.catergory=catergory;
    this.medicalCondition=medicalCondition;
}
//users will be prompted to enter a south african id which is 12 charcters,this my choice to add its not a requirement
    public boolean idLenght(String patientId){
        return patientId.length() == 12;
    }
 
 //getters 
 public String getPatientId(){
     return patientId; }
 public String getFirstName(){
     return firstName;}
 public String getlastName(){
     return lastName;}
 public int getAge(){
     return Age;}
 public genderCode getGender(){
         return gender;}
 public PatientCatergory catergory(){
     return catergory;}
 public String getmedicalCondition(){ 
     return medicalCondition;}
 public Integer getBedNo(){
     return bedNo;}
 //setters
 public void setFirstName(String firstName){
     this.firstName=firstName;}
 public void setlastName(String lastName){
this.lastName=lastName;}
 public void setAge(int Age){
     this.Age=Age;}
 public void setGender(genderCode gender){
     this.gender=gender;
 }
 public void setCatergory(PatientCatergory catergory){
     this.catergory=catergory;
 }
 public void setMedicalConditoon(String medicalCondition){
     this.medicalCondition=medicalCondition;
 }
 public void setBedNo(Integer bedNo){
     this.bedNo=bedNo;
 }
 
@Override
 public String toString(){
     String bedManagements=(bedNo !=null)? ("B"+String.format("%02d", bedNo)): "N/A";
     return "ID:" + patientId + " "+
             "Name:" + firstName+" "+
             "lastname: "+lastName +" "+
             "Age :" + Age + " "+
             "Gender :"+ gender + " "+
             "catergory :"+ catergory + " "+
             "condition :" + medicalCondition + " "+
             "Bed :" + bedManagements;
             
             
 }
 
 }  

