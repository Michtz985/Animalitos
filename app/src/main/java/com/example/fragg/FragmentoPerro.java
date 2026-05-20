package com.example.fragg;

import android.app.Fragment;
import android.media.MediaPlayer; // Importante para el audio
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class FragmentoPerro extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 1. Inflamos el diseño visual del perro
        View vista = inflater.inflate(R.layout.fragmento_perro, container, false);

        // 2. Buscamos el sonido en res/raw y lo reproducimos
        MediaPlayer mp = MediaPlayer.create(getActivity(), R.raw.perrom);
        if (mp != null) {
            mp.start(); // El perro ladra en cuanto aparece en pantalla
        }

        return vista;
    }
}