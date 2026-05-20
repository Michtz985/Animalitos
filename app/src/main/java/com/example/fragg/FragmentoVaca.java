package com.example.fragg;

import android.app.Fragment;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class FragmentoVaca extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 1. Inflamos el diseño visual de la vaca
        View vista = inflater.inflate(R.layout.fragmento_vaca, container, false);

        // 2. Buscamos el sonido en res/raw y lo reproducimos
        MediaPlayer mp = MediaPlayer.create(getActivity(), R.raw.vacam);
        if (mp != null) {
            mp.start(); // La vaca muje en cuanto aparece en pantalla
        }

        return vista;
    }
}