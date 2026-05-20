package com.example.fragg;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class MainActivity extends Activity {

    ListView lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Carga nuestro diseño con el ListView y el FrameLayout

        lista = findViewById(R.id.listadoAnimales);

        // Definimos las opciones de la lista
        String[] animales = {"Perro", "Gato", "Vaca"};

        // Creamos el adaptador para meter los textos a la lista
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                animales
        );
        lista.setAdapter(adapter);

        // CARGA INICIAL: Arrancamos con el perro para que la mitad de abajo no inicie vacía
        reemplazarFragmento(new FragmentoPerro());

        // DETECTOR DE CLICS: Detecta cuál animal seleccionaste
        lista.setOnItemClickListener((parent, view, position, id) -> {
            switch (position) {
                case 0: // Seleccionó Perro
                    reemplazarFragmento(new FragmentoPerro());
                    break;
                case 1: // Seleccionó Gato
                    reemplazarFragmento(new FragmentoGato());
                    break;
                case 2: // Seleccionó Vaca
                    reemplazarFragmento(new FragmentoVaca());
                    break;
            }
        });
    }

    // MÉTODO AUXILIAR: Transacciona e intercambia los fragmentos en el contenedor de abajo
    public void reemplazarFragmento(Fragment fragmento) {
        FragmentManager fragmentManager = getFragmentManager();
        fragmentManager.beginTransaction()
                .replace(R.id.contenedorDetalle, fragmento)
                .commit();
    }
}