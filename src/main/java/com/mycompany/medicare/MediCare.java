/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.medicare;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author HLELOLWENKOSI
 */
public class MediCare {

    public static void main(String[] args) {
        ArrayList<patientManagement> registeredPatients = new ArrayList<>();
        wardManagement ward = new wardManagement();
        Reports report = new Reports();

        Scanner scan = new Scanner(System.in);
        boolean run = true;
        while (run) {
            System.out.println("**********Welcome to medicare patients management program**********");
            System.out.println("1.register a new patient");
            System.out.println("2.search for patient using patients id.");
            System.out.println("3.update existing patients details");
            System.out.println("4.delete a a patient ");
            System.out.println("5.reports");
            System.out.println("6.exit");
            System.out.println("please enter a choice");

            int choice = scan.nextInt();
            scan.nextLine();
            switch (choice) {
                case 1: {

                    System.out.println("patient registrations");
                    System.out.println("enter patient ID");
                    String paientId = scan.nextLine();
                    boolean idExists = false;
                    for (patientManagement p : registeredPatients) {
                        if (p.getPatientId().equals(paientId)) {
                            idExists = true;
                            break;
                        }
                    }
                    if (idExists) {
                        System.out.println("A patient with this ID is already registered");
                        break;
                    }
                    System.out.println("enter patient first name");
                    String firstName = scan.nextLine();
                    System.out.println("enter patient lastname");
                    String lastName = scan.nextLine();
                    System.out.println("enter patient age");
                    int Age = scan.nextInt();
                    scan.nextLine();
                    patientManagement.genderCode genderRole = null;
                    System.out.println("enter gender Male or Female");
                    String Input = scan.nextLine();
                    try {
                        genderRole = patientManagement.genderCode.valueOf(Input);
                        if (genderRole == patientManagement.genderCode.Female) {
                            System.out.println(" captured success");
                        } else {
                            System.out.println("captured");
                        }
                    } catch (IllegalArgumentException PDFG) {
                        System.out.println("invalid gender role");
                        break;
                    }
                    Integer bedChoice = null;
                    Integer wardChoice = null;
                    patientManagement.PatientCatergory category = null;
                    System.out.println("INPATIENT, OUTPATIENT or EMERGENCY");
                    String nurseInput = scan.nextLine().toUpperCase();
                    try {
                        category = patientManagement.PatientCatergory.valueOf(nurseInput);
                        if (category == patientManagement.PatientCatergory.INPATIENT) {
                            ward.wardLayout();
                            if (ward.isWardFull()) {
                                System.out.println("No beds available — cannot register as INPATIENT");
                                break;
                            }
                            System.out.println("enter ward number");
                            wardChoice = scan.nextInt();
                            scan.nextLine();
                            System.out.println("enter bed number to allocate");
                            bedChoice = scan.nextInt();
                            scan.nextLine();
                            boolean allocated = ward.allocateBed(bedChoice, paientId);
                            if (!allocated) {
                                System.out.println("registration cancelled — bed allocation failed");
                                break;
                            }

                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("invalid category please enter INPATIENT,OUTPATIENT,EMERGENCY");
                        break;

                    }
                    System.out.println("patients medical condition");
                    String medicalCondition = scan.nextLine();
                    try {
                        patientManagement newPatients;
                        if (category == patientManagement.PatientCatergory.INPATIENT) {
                            newPatients = new Inpatient(paientId, firstName, lastName, Age, genderRole, medicalCondition, wardChoice, bedChoice);
                        } else {
                            newPatients = new patientManagement(paientId, firstName, lastName, Age, genderRole, category, medicalCondition);
                        }
                        registeredPatients.add(newPatients);
                        System.out.println("user registered successfully");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                break;

                case 2: {
                    System.out.println("search by entering patients id");
                    String searchId = scan.nextLine();
                    patientManagement found = null;
                    for (patientManagement id : registeredPatients) {
                        if (id.getPatientId().equals(searchId)) {
                            found = id;
                            break;
                        }
                        break;

                    }
                    if (found != null) {
                        System.out.println("patient found:");
                        System.out.println(found);
                    } else {
                        System.out.println("ID non existant");
                    }

                }
                case 3: {
                    System.out.println("enter patient id to update");
                    String updateClient = scan.nextLine();
                    patientManagement found = null;
                    for (patientManagement id : registeredPatients) {
                        if (id.getPatientId().equals(updateClient)) {
                            found = id;
                            break;
                        }
                    }
                    if (found == null) {
                        System.out.println("no existing client to update");
                        break;
                    }
                    System.out.println("enter new first name");
                    String newfistName = scan.nextLine();
                    found.setFirstName(newfistName);
                    System.out.println("enter new last name");
                    String newlastName = scan.nextLine();
                    found.setlastName(newlastName);
                    System.out.println("enter new age ");
                    int NewAge = scan.nextInt();
                    scan.nextLine();
                    found.setAge(NewAge);
                    System.out.println("enter new patient category :INPATIENT, OUTPATIENT or EMERGENCY)");
                    String catergoryInput = scan.nextLine().toUpperCase();
                    patientManagement.PatientCatergory newCategory = null;
                    try {
                        newCategory = patientManagement.PatientCatergory.valueOf(catergoryInput);
                        found.setCatergory(newCategory);
                        System.out.println("successfullly updated");
                    } catch (IllegalArgumentException e) {
                        System.out.println("invalid catergory entered make sure to use all capss!!");
                    }
                    break;
                }
                case 4: {
                    System.out.println("enter patient id to delete patient");
                    String deleteId = scan.nextLine();
                    patientManagement found = null;
                    for (patientManagement id : registeredPatients) {
                        if (id.getPatientId().equals(deleteId)) {
                            found = id;
                            break;
                        }
                    }
                    if (found != null) {
                        if (found instanceof Inpatient) {
                            ward.dischargeById(found.getPatientId());
                        }
                        registeredPatients.remove(found);
                        System.out.println("patient successfully deleted");
                    } else {
                        System.out.println("id number is non-existant");
                    }
                }
                break;

                case 5: {
                    boolean subMenu = true;
                    while (subMenu) {
                        System.out.println("\n--- Reports Menu ---");
                        System.out.println("1.display all registered patients");
                        System.out.println("2.display total number of registered patients");
                        System.out.println("3.display ward layout");
                        System.out.println("4.display available beds");
                        System.out.println("5.display occupied beds");
                        System.out.println("6.display total number of occupied beds");
                        System.out.println("7.display ward occupancy percentage");
                        System.out.println("8.sort patients by surname");
                        System.out.println("9.sort patients by patient id");
                        System.out.println("10.back to main menu");
                        System.out.println("enter a choice");

                        int sub = scan.nextInt();
                        scan.nextLine();
                        switch (sub) {
                            case 1: {
                                report.displayRegistredP(registeredPatients);
                                break;
                            }
                            case 2: {
                                report.DisplayTotalregisterpatients(registeredPatients);
                                break;
                            }
                            case 3: {
                                ward.wardLayout();
                                break;
                            }
                            case 4: {
                                report.displayAvailableBeds(ward);
                                break;
                            }
                            case 5: {
                                report.displayOccupiedBeds(ward);
                            }
                            case 6: {
                                report.countOccupiedBeds(ward);
                                break;
                            }
                            case 7: {
                                report.displayOccupancyPercentage(ward);
                                break;
                            }
                           
                            case 8: {
                                report.SortBySurname(registeredPatients);
                                break;
                            }
                            case 9: {
                                report.SortById(registeredPatients);
                                break;
                            }
                             case 10: {
                                subMenu = false;
                                break;

                            }

                            default:
                                System.out.println("invalid choice entered");

                        }

                    }
                    break;
                }
                case 6: {
                    System.out.println("exiting program");
                    run = false;
                    break;
                }

                default:
                    System.out.println("invalid choice entered ");
            }

        }

    }
}
