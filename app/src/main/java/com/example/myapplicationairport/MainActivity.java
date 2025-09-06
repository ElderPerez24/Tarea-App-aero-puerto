package com.example.myapplicationairport;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SearchView searchView;
    private ConsultaAdapter adapter;
    private List<Consulta> consultas;
    private List<Consulta> consultasFiltradas;
    private ActivityResultLauncher<Intent> nuevaConsultaLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        registrarLauncher();
        inicializarVistas();
        inicializarDatos();
        configurarRecyclerView();
        configurarBuscador();
        configurarBotonNuevaConsulta();
    }

    private void registrarLauncher() {
        nuevaConsultaLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Consulta nuevaConsulta = (Consulta) result.getData().getSerializableExtra("nueva_consulta");
                    if (nuevaConsulta != null) {
                        agregarNuevaConsulta(nuevaConsulta);
                    }
                }
            });
    }

    private void inicializarVistas() {
        recyclerView = findViewById(R.id.recyclerViewConsultas);
        searchView = findViewById(R.id.searchView);
    }

    private void inicializarDatos() {
        consultas = new ArrayList<>();
        consultasFiltradas = new ArrayList<>();

        agregarConsulta("Argentina", "M", "huella1", 120000);
        agregarConsulta("Brasil", "F", "huella2", 90000);
        agregarConsulta("Chile", "M", "huella3", 60000);
    }

    private void configurarRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ConsultaAdapter(consultasFiltradas);
        recyclerView.setAdapter(adapter);
    }

    private void configurarBuscador() {
        searchView.setQueryHint("Buscar por nacionalidad o sexo");
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filtrarConsultas(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filtrarConsultas(newText);
                return true;
            }
        });
    }

    private void configurarBotonNuevaConsulta() {
        FloatingActionButton fab = findViewById(R.id.fabNuevaConsulta);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(this, NuevaConsultaActivity.class);
            nuevaConsultaLauncher.launch(intent);
        });
    }

    private void agregarConsulta(String nacionalidad, String sexo, String huella, long tiempo) {
        if (nacionalidad != null && sexo != null && huella != null) {
            Consulta consulta = new Consulta(nacionalidad, sexo, huella, tiempo);
            consultas.add(consulta);
            consultasFiltradas.add(consulta);
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    private void agregarNuevaConsulta(Consulta consulta) {
        if (consulta != null) {
            consultas.add(consulta);
            consultasFiltradas.add(consulta);
            adapter.notifyItemInserted(consultasFiltradas.size() - 1);
            Toast.makeText(this, "Consulta guardada con éxito", Toast.LENGTH_SHORT).show();
        }
    }

    private void filtrarConsultas(String texto) {
        consultasFiltradas.clear();
        if (texto == null || texto.isEmpty()) {
            consultasFiltradas.addAll(consultas);
        } else {
            String textoBusqueda = texto.toLowerCase().trim();
            for (Consulta consulta : consultas) {
                if (consulta.getNacionalidad().toLowerCase().contains(textoBusqueda) ||
                    consulta.getSexo().toLowerCase().contains(textoBusqueda)) {
                    consultasFiltradas.add(consulta);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}
