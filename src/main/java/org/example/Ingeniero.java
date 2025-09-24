package org.example;

public class Ingeniero extends Persona{
    private String especiality;

    public String getEspecialidad() {
        return especiality;
    }

    public void setEspecialidad(String especialidad) {
        this.especiality = especialidad;
    }

    @Override
    public String toString() {
        return super.toString() + ' ' +  especiality;
    }
}
