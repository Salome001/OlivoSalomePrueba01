package uta.edu.ec.prueba010olivosalome;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
public class PantallaOperacion extends AppCompatActivity {

    EditText txtNombre, txtApellido, edtDividiendo, edtDivisor, edtNumero;
    Button btnMostrar, btnCerrar;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_operacion);

        txtNombre = findViewById(R.id.txtNombre);
        txtApellido = findViewById(R.id.txtApellido);
        edtDividiendo = findViewById(R.id.edtDividiendo);
        edtDivisor = findViewById(R.id.edtDivisor);
        edtNumero = findViewById(R.id.edtNumero);
        btnMostrar = findViewById(R.id.btnMostrar);
        btnCerrar = findViewById(R.id.btnCerrar);
        txtResultado = findViewById(R.id.txtResultado);

        // RECIBIR NOMBRE Y APELLIDO
        String nombre = getIntent().getStringExtra("nombre");
        String apellido = getIntent().getStringExtra("apellido");

        txtNombre.setText(nombre);
        txtApellido.setText(apellido);

        btnMostrar.setOnClickListener(v -> {

            String d1 = edtDividiendo.getText().toString();
            String d2 = edtDivisor.getText().toString();
            String numero = edtNumero.getText().toString();

            if(d1.isEmpty() || d2.isEmpty() || numero.isEmpty()){
                txtResultado.setText("Ingrese todos los datos");
                return;
            }

            int dividiendo = Integer.parseInt(d1);
            int divisor = Integer.parseInt(d2);

            if(divisor == 0){
                txtResultado.setText("Divisor no puede ser 0");
                return;
            }

            int parte = dividiendo / divisor;
            int residuo = dividiendo % divisor;

            String invertido = new StringBuilder(numero).reverse().toString();

            // MANDAR RESULTADOS A PANTALLA LECTURA
            Intent i = new Intent(this, PantallaLectura.class);

            i.putExtra("dividiendo", dividiendo);
            i.putExtra("divisor", divisor);
            i.putExtra("parte", parte);
            i.putExtra("residuo", residuo);
            i.putExtra("invertido", invertido);

            startActivity(i);

        });

        btnCerrar.setOnClickListener(v -> finish());

    }
}