    package com.cibertec.gestiondeproductos_app_contrerasquintanajazmin

    import android.content.Intent
    import android.os.Bundle
    import androidx.appcompat.app.AppCompatActivity
    import com.cibertec.gestiondeproductos_app_contrerasquintanajazmin.databinding.ActivityMainBinding

    class MainActivity : AppCompatActivity() {

        private lateinit var binding: ActivityMainBinding

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            setupClickListeners()
        }

        private fun setupClickListeners() {
            // Botón Lista de Productos
            binding.btnLista.setOnClickListener {
                val intent = Intent(this, ProductListActivity::class.java)
                startActivity(intent)
            }

            // Botón Registrar Producto (por si lo necesitas después)
            binding.btnRegistrar.setOnClickListener {
                // Aquí puedes abrir la actividad de registro cuando la tengas
                // val intent = Intent(this, RegisterProductActivity::class.java)
                // startActivity(intent)
            }

            // Botón Configuración (opcional)
            binding.btnConfig.setOnClickListener {
                // Aquí puedes abrir la actividad de configuración cuando la tengas
                // val intent = Intent(this, SettingsActivity::class.java)
                // startActivity(intent)
            }
        }
    }
