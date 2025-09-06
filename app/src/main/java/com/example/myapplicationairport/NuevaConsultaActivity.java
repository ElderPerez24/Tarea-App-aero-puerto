package com.example.myapplicationairport;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class NuevaConsultaActivity extends AppCompatActivity {

    private EditText editTextNacionalidad;
    private RadioGroup radioGroupSexo;
    private EditText editTextHuella;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nueva_consulta);

        // Inicializar vistas
        editTextNacionalidad = findViewById(R.id.editTextNacionalidad);
        radioGroupSexo = findViewById(R.id.radioGroupSexo);
        editTextHuella = findViewById(R.id.editTextHuella);
        Button buttonGuardar = findViewById(R.id.buttonGuardar);

        // Configurar botón guardar
        buttonGuardar.setOnClickListener(v -> guardarConsulta());
    }

    private void guardarConsulta() {
        String nacionalidad = editTextNacionalidad.getText().toString().trim();
        String huella = editTextHuella.getText().toString().trim();
        String sexo = radioGroupSexo.getCheckedRadioButtonId() == R.id.radioButtonM ? "M" : "F";

        if (nacionalidad.isEmpty() || huella.isEmpty()) {
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Crear nueva consulta y enviarla de vuelta
        Consulta nuevaConsulta = new Consulta(nacionalidad, sexo, huella, System.currentTimeMillis());
        Intent resultIntent = new Intent();
        resultIntent.putExtra("nueva_consulta", nuevaConsulta);
        setResult(RESULT_OK, resultIntent);
        finish();
    }
}
