package com.example.fragg;

import android.app.Fragment;
import android.media.MediaPlayer; // Para controlar el audio
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class FragmentoGato extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 1. Inflamos el diseño del fragmento en una variable vista
        View vista = inflater.inflate(R.layout.fragmento_gato, container, false);

        // 2. Cargamos y reproducimos el sonido del gato desde tu carpeta 'raw'
        // (Asegúrate de tener el archivo miau.mp3 o gato_sonido.mp3 adentro de res/raw)
        MediaPlayer mp = MediaPlayer.create(getActivity(), R.raw.gatom);
        if (mp != null) {
            mp.start(); // El sonido se reproduce automáticamente al abrir el fragmento
        }

        return vista;
    }
}