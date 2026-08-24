package com.mycompany.medicare;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
/**
 *
 * @author HLELOLWENKOSI
 */
public class jUnitTest {
    
    public jUnitTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    @Test
public void testRegisterPatient_validData() {
    patientManagement p = new patientManagement("123456789012", "sandile", "mbuyisa", 20,
            patientManagement.genderCode.Male, patientManagement.PatientCatergory.OUTPATIENT, "Flu");
    assertEquals("123456789012", p.getPatientId());
}
@Test
public void testSearchPatient_found() {
    ArrayList<patientManagement> list = new ArrayList<>();
    patientManagement p = new patientManagement("123456789012", "sandile", "mbuyisa", 20,
            patientManagement.genderCode.Male, patientManagement.PatientCatergory.OUTPATIENT, "Flu");
    list.add(p);

    patientManagement found = null;
    for (patientManagement x : list) {
        if (x.getPatientId().equals("123456789012")) { found = x; break; }
    }
    assertNotNull(found);
}
@Test
public void testUpdatePatient_changesName() {
    patientManagement p = new patientManagement("123456789012", "sandile", "mbuyisa", 20,
            patientManagement.genderCode.Male, patientManagement.PatientCatergory.OUTPATIENT, "Flu");
    p.setFirstName("sandile");
    assertEquals("sandile", p.getFirstName());
}
@Test
public void testDeletePatient_removesFromList() {
    ArrayList<patientManagement> list = new ArrayList<>();
    patientManagement p = new patientManagement("123456789012", "sandile", "mbuyisa", 20,
            patientManagement.genderCode.Male, patientManagement.PatientCatergory.OUTPATIENT, "Flu");
    list.add(p);
    list.remove(p);
    assertTrue(list.isEmpty());
}
@Test
public void testAllocateBed_freeBed_succeeds() {
    wardManagement ward = new wardManagement();
    boolean result = ward.allocateBed(1, "123456789012");
    assertTrue(result);
}
@Test
public void testReleaseBed_freesIt() {
    wardManagement ward = new wardManagement();
    ward.allocateBed(1, "123456789012");
    ward.dischargeById("123456789012");
    
    boolean result = ward.allocateBed(1, "999999999999");
    assertTrue(result);
}
@Test
public void testAllocateBed_alreadyOccupied_fails() {
    wardManagement ward = new wardManagement();
    ward.allocateBed(1, "123456789012");
    boolean result = ward.allocateBed(1, "999999999999"); 
    assertFalse(result);
}
@Test
public void testAllocateBed_wardFull_fails() {
    wardManagement ward = new wardManagement();
    for (int i = 1; i <= 20; i++) {
        ward.allocateBed(i, "patient" + i);
    }
    boolean result = ward.allocateBed(1, "one-more-patient");
    assertFalse(result);
}
@Test
public void testDuplicatePatientId_isFound() {
    ArrayList<patientManagement> list = new ArrayList<>();
    patientManagement p1 = new patientManagement("123456789012", "sandile", "mbuyisa", 20,
            patientManagement.genderCode.Male, patientManagement.PatientCatergory.OUTPATIENT, "Flu");
    list.add(p1);


    String newId = "123456789012"; 
    boolean idExists = false;
    for (patientManagement p : list) {
        if (p.getPatientId().equals(newId)) {
            idExists = true;
            break;
        }
    }
    assertTrue(idExists); 
}
@Test
public void testSortBySurname_ordersCorrectly() {
    ArrayList<patientManagement> list = new ArrayList<>();
    list.add(new patientManagement("111111111111", "A", "Zulu", 20,
            patientManagement.genderCode.Male, patientManagement.PatientCatergory.OUTPATIENT, "Flu"));
    list.add(new patientManagement("222222222222", "B", "Alpha", 25,
            patientManagement.genderCode.Female, patientManagement.PatientCatergory.OUTPATIENT, "Cold"));

    Reports report = new Reports();
    report.SortBySurname(list);

    assertEquals("Alpha", list.get(0).getlastName()); 
    assertEquals("Zulu", list.get(1).getlastName());
}
@Test
public void testSortById_ordersCorrectly() {
    ArrayList<patientManagement> list = new ArrayList<>();
    list.add(new patientManagement("222222222222", "B", "vusi", 25,
            patientManagement.genderCode.Female, patientManagement.PatientCatergory.OUTPATIENT, "Cold"));
    list.add(new patientManagement("111111111111", "A", "Julias", 30,
            patientManagement.genderCode.Male, patientManagement.PatientCatergory.OUTPATIENT, "Flu"));

    Reports report = new Reports();
    report.SortById(list);

    assertEquals("111111111111", list.get(0).getPatientId()); 
    assertEquals("222222222222", list.get(1).getPatientId());
}

}
