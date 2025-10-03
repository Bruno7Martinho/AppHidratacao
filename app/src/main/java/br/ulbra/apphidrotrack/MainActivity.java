package br.ulbra.apphidrotrack;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText txtPeso, txtIdade,txtAgua, txtMeta, txtRestante;
    Button btnCalcular ;
    RadioGroup opcoes;
    RadioButton btnSedentario, btnModerado, btnIntenso;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtPeso = findViewById(R.id.txtPeso);
        txtAgua = findViewById(R.id.txtAgua);
        txtIdade = findViewById(R.id.txtIdade);
        txtMeta = findViewById(R.id.txtMeta);
        txtRestante = findViewById(R.id.txtRestante);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnSedentario = findViewById(R.id.btnSedentario);
        btnModerado = findViewById(R.id.btnModerado);
        btnIntenso = findViewById(R.id.btnIntenso);
        opcoes = (RadioGroup) findViewById(R.id.opcoes);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            double peso, agua, consumoBase=0, consumoTotal=0,restante=0;

            peso = Double.parseDouble(txtPeso.getText().toString());
            agua = Double.parseDouble(txtAgua.getText().toString());

            consumoBase = peso * 35;

            int extra=0;
            int op = opcoes.getCheckedRadioButtonId();
                if (op == R.id.btnIntenso) {
                   extra =0;
                } else if (op == R.id.btnModerado) {
                    extra = 300;
                } else {
                    extra=600;
                }

                  consumoTotal = consumoBase+extra;

                  restante = consumoTotal - agua;

                 txtMeta.setText(consumoTotal + " ml de água");

                 txtRestante.setText(restante + " ml de água");

            }
        });


    }
}