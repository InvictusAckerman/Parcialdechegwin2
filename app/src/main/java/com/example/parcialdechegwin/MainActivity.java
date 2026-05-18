package com.example.parcialdechegwin;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etCodigo, etTitulo, etAutor, etPrecio;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar vistas
        etCodigo = findViewById(R.id.etCodigo);
        etTitulo = findViewById(R.id.etTitulo);
        etAutor = findViewById(R.id.etAutor);
        etPrecio = findViewById(R.id.etPrecio);
        tvResultado = findViewById(R.id.tvResultado);

        Button btnMostrar = findViewById(R.id.btnMostrar);
        Button btnLimpiar = findViewById(R.id.btnLimpiar);
        Button btnES = findViewById(R.id.btnES);
        Button btnEN = findViewById(R.id.btnEN);
        Button btnSalirInterface = findViewById(R.id.btnSalirInterface);
        Button btnColor = findViewById(R.id.btnColor);

        // Registrar menú contextual sobre el TextView
        registerForContextMenu(tvResultado);

        // Botón Mostrar Información
        btnMostrar.setOnClickListener(v -> {
            String codigo = etCodigo.getText().toString();
            String titulo = etTitulo.getText().toString();
            String autor = etAutor.getText().toString();
            String precio = etPrecio.getText().toString();

            if (codigo.isEmpty() || titulo.isEmpty() || autor.isEmpty() || precio.isEmpty()) {
                Toast.makeText(this, R.string.error_campos, Toast.LENGTH_SHORT).show();
                return;
            }

            String info = getString(R.string.hint_codigo) + ": " + codigo + "\n" +
                         getString(R.string.hint_titulo) + ": " + titulo + "\n" +
                         getString(R.string.hint_autor) + ": " + autor + "\n" +
                         getString(R.string.hint_precio) + ": " + precio;
            tvResultado.setText(info);
        });

        // Botón Limpiar
        btnLimpiar.setOnClickListener(v -> limpiarFormulario());

        // Botón Salir de la Interfaz
        btnSalirInterface.setOnClickListener(v -> finish());

        // Botón físico para cambiar color del texto
        btnColor.setOnClickListener(v -> {
            // Cambia el color del texto a Azul (puedes cambiarlo a otro si prefieres)
            tvResultado.setTextColor(Color.BLUE);
        });

        // Configurar botones de cambio de idioma
        btnES.setOnClickListener(v -> cambiarIdioma("es"));
        btnEN.setOnClickListener(v -> cambiarIdioma("en"));
    }

    // Método para cambiar el idioma de la aplicación dinámicamente
    private void cambiarIdioma(String lenguaje) {
        Locale locale = new Locale(lenguaje);
        Locale.setDefault(locale);
        Resources res = getResources();
        Configuration config = res.getConfiguration();
        config.setLocale(locale);
        res.updateConfiguration(config, res.getDisplayMetrics());
        
        // Reiniciar la actividad para que los cambios surtan efecto
        recreate();
    }

    private void limpiarFormulario() {
        etCodigo.setText("");
        etTitulo.setText("");
        etAutor.setText("");
        etPrecio.setText("");
        tvResultado.setText("");
        tvResultado.setTextColor(Color.BLACK); // Resetear color al limpiar
    }

    // Parte 1 - Menú de Opciones
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_nuevo) {
            limpiarFormulario();
            return true;
        } else if (id == R.id.menu_informacion) {
            mostrarInformacionEstudiante();
            return true;
        } else if (id == R.id.menu_salir) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void mostrarInformacionEstudiante() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.menu_informacion)
                .setMessage(R.string.student_info)
                .setPositiveButton("OK", null)
                .show();
    }

    // Parte 2 - Menú Contextual
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctx_cambiar_color) {
            // Acción: Cambiar color del texto a Azul (lo que pide el profe)
            tvResultado.setTextColor(Color.BLUE);
            return true;
        } else if (id == R.id.ctx_limpiar_texto) {
            // Acción: Vaciar TextView
            tvResultado.setText("");
            return true;
        } else if (id == R.id.ctx_mostrar_mensaje) {
            // Acción: Mostrar Toast
            Toast.makeText(this, R.string.toast_message, Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
