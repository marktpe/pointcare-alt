package com.example.backend;

public class VisitValidator {

    public boolean canSign(String clinicianRole, String visitType) {
        return !("START_OF_CARE".equals(visitType) && "PTA".equals(clinicianRole));
    }
}
