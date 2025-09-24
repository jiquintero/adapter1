package org.example;

public class Medico extends Persona {
    private String hospital;

    public String getHospital() {
        return hospital;
    }

    public void setHospital(String hospital) {
        this.hospital = hospital;
    }

    @Override
    public String toString() {
        return super.toString() + ' ' +  hospital;
    }
}
