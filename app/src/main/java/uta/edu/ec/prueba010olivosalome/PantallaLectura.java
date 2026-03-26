package uta.edu.ec.prueba010olivosalome;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
public class PantallaLectura extends AppCompatActivity {

    EditText txtDividiendo, txtDivisor, txtParte, txtResiduo, txtInvertido;
    Button btnSiguiente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_lectura);

        txtDividiendo = findViewById(R.id.txtDividiendo);
        txtDivisor = findViewById(R.id.txtDivisor);
        txtParte = findViewById(R.id.txtParte);
        txtResiduo = findViewById(R.id.txtResiduo);
        txtInvertido = findViewById(R.id.txtInvertido);

        btnSiguiente = findViewById(R.id.btnSiguiente);

        Intent datos = getIntent();

        if(datos.hasExtra("dividiendo")){

            txtDividiendo.setText("" + datos.getIntExtra("dividiendo",0));
            txtDivisor.setText("" + datos.getIntExtra("divisor",0));
            txtParte.setText("" + datos.getIntExtra("parte",0));
            txtResiduo.setText("" + datos.getIntExtra("residuo",0));
            txtInvertido.setText(datos.getStringExtra("invertido"));

        }

        btnSiguiente.setOnClickListener(v -> {
            startActivity(new Intent(this, PantallaPersona.class));
        });

    }
}
