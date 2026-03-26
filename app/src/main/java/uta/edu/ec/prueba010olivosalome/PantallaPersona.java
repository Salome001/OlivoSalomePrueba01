package uta.edu.ec.prueba010olivosalome;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
public class PantallaPersona extends AppCompatActivity {

    EditText edtNombre, edtApellido;
    Button btnSiguiente, btnCerrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_persona);

        edtNombre = findViewById(R.id.edtNombre);
        edtApellido = findViewById(R.id.edtApellido);
        btnSiguiente = findViewById(R.id.btnSiguiente);
        btnCerrar = findViewById(R.id.btnCerrar);

        btnSiguiente.setOnClickListener(v -> {

            String nombre = edtNombre.getText().toString();
            String apellido = edtApellido.getText().toString();

            Intent i = new Intent(this, PantallaOperacion.class);
            i.putExtra("nombre", nombre);
            i.putExtra("apellido", apellido);
            startActivity(i);

        });

        btnCerrar.setOnClickListener(v -> finish());
    }
}