package com.example.appcita30_09_2025;

import java.util.ArrayList;

public class basurita
{
    private ArrayList <String> cadenitas;

    public basurita() {
        cadenitas = new ArrayList<>();
        cadenitas.add("Enero");
        cadenitas.add("Febrero");
        cadenitas.add("Marzo");
        cadenitas.add("Abril");
        cadenitas.add("Mayo");
        cadenitas.add("Junio");
        cadenitas.add("Julio");
        cadenitas.add("Agosto");
        cadenitas.add("Septiempre");
        cadenitas.add("Octubre");
        cadenitas.add("Noviembre");
        cadenitas.add("Diciembre");
    }

    public ArrayList<String> regresa(){
        return cadenitas;
    }


}