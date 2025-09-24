package org.example;

public class Main {
    public static void main(String[] args) {

        // Rama DEV

        IngenieroAdapter ingeniero = new IngenieroAdapter(new Ingeniero());

        System.out.println(ingeniero.usarIA());;

        MedicoAdapter medico = new MedicoAdapter(new Medico());
        System.out.println(medico.usarIA());

    }
}