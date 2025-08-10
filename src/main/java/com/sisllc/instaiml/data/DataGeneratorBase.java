/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.github.javafaker.Faker;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;
import org.apache.commons.lang3.StringUtils;

public class DataGeneratorBase {

    public static final Random rand = new Random();
    public static final Faker NET_FAKER = new Faker();

    public static final List<String> MED_SPECIALTIES = List.of("Allergy and immunology", "Anesthesiology", "Dermatology", "Diagnostic radiology",
        "Emergency medicine", "Family medicine", "Internal medicine", "Medical genetics", "Neurology", "Nuclear medicine", "Obstetrics and gynecology",
        "Ophthalmology", "Pathology", "Pediatrics", "Physical medicine and rehabilitation", "Preventive medicine", "Psychiatry", "Radiation oncology",
        "Surgery", "Urology");

    protected static String generateAgeGroupBracket() {
        StringBuilder sb = new StringBuilder();
        int ndx = NET_FAKER.number().numberBetween(0, 6);
        if (ndx >= 6) {
            sb.append("60+");
        } else {
            sb.append(ndx);
            if (ndx > 0) {
                sb.append(0);
            }
            sb.append("-");

            if (ndx > 0) {
                sb.append(ndx);
            }
            sb.append(9);
        }
        return sb.toString();
    }
   
    protected static String getStateAbbr() {
        String stateAbbr = NET_FAKER.address().stateAbbr();
        if (StringUtils.isNotEmpty(stateAbbr)) {
            return stateAbbr;
        }
        
        return "MI";
    }
        
    protected static String getZipCodeByStateAbbr(String stateAbbr) {
        String zipCode = NET_FAKER.address().zipCodeByState(stateAbbr);
        if (StringUtils.isNotEmpty(zipCode)) {
            return zipCode;
        }        
        return "48198";
    }

    protected static Instant getInstant(int from, int to) {
        Instant fakerInstant = Instant.now().minus(NET_FAKER.number().numberBetween(from, to), ChronoUnit.DAYS);

        return fakerInstant;
    }

}
