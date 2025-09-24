package org.example;

public class IngenieroAdapter implements UsarIA {

    IngenieroAdapter(Ingeniero ingeniero){}

    @Override
    public String usarIA() {
        return "Ingeniero usando IA";
    }
}
