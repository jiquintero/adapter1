package org.example;

public class MedicoAdapter implements UsarIA {

    MedicoAdapter(Medico medico){
    }

    @Override
    public String usarIA() {
        return "Médico usando IA";
    }
}
