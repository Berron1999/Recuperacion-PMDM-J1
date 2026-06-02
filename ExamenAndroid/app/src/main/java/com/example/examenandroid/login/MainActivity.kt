package com.example.examenandroid.login

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examenandroid.R
import com.example.examenandroid.databinding.ActivityMainBinding
import com.example.examenandroid.menu.MenuActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

/**
 * Pantalla de inicio de sesión / registro.
 *
 * Permite al usuario autenticarse con correo y contraseña contra Firebase
 * Authentication, o crear una cuenta nueva reutilizando los mismos campos.
 */
class MainActivity : AppCompatActivity() {

    // View Binding: acceso tipado a las vistas del layout sin usar findViewById.
    private lateinit var binding: ActivityMainBinding

    // Punto de entrada a Firebase Authentication.
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Inflamos el layout con View Binding y lo asignamos como contenido de la Activity.
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ajusta el padding del contenido para que no quede tapado por las barras del sistema
        // (barra de estado y de navegación) al usar edge-to-edge.
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Obtenemos la instancia de FirebaseAuth con la que haremos login y registro.
        auth = FirebaseAuth.getInstance()

        // Asociamos cada botón con su acción.
        binding.btnLogin.setOnClickListener { onLoginClick() }
        binding.btnRegister.setOnClickListener { onRegisterClick() }
    }

    /** Se ejecuta al pulsar "Entrar": lee los campos, valida y lanza el login. */
    private fun onLoginClick() {
        val email = binding.etEmail.text?.toString()?.trim().orEmpty()
        val password = binding.etPassword.text?.toString().orEmpty()

        // Si la validación local falla, no llegamos a llamar a Firebase.
        if (!validate(email, password)) return

        login(email, password)
    }

    /** Se ejecuta al pulsar "Crear cuenta": reutiliza los mismos campos y validación que el login. */
    private fun onRegisterClick() {
        val email = binding.etEmail.text?.toString()?.trim().orEmpty()
        val password = binding.etPassword.text?.toString().orEmpty()

        if (!validate(email, password)) return

        register(email, password)
    }

    /** Inicia sesión en Firebase con el correo y contraseña indicados. */
    private fun login(email: String, password: String) {
        // Deshabilita los botones mientras se procesa para evitar pulsaciones repetidas.
        setButtonsEnabled(false)

        auth.signInWithEmailAndPassword(email, password)
            // La operación es asíncrona; este callback se ejecuta cuando termina.
            .addOnCompleteListener(this) { task ->
                setButtonsEnabled(true)
                if (task.isSuccessful) {
                    Toast.makeText(this, R.string.login_success, Toast.LENGTH_SHORT).show()
                    irAlMenu()
                } else {
                    // Si falla, traducimos la excepción a un mensaje para el usuario.
                    handleLoginError(task.exception)
                }
            }
    }

    /** Crea una cuenta nueva en Firebase con el correo y contraseña indicados. */
    private fun register(email: String, password: String) {
        setButtonsEnabled(false)

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                setButtonsEnabled(true)
                if (task.isSuccessful) {
                    // createUserWithEmailAndPassword ya deja al usuario con sesión iniciada.
                    Toast.makeText(this, R.string.register_success, Toast.LENGTH_SHORT).show()
                    irAlMenu()
                } else {
                    handleRegisterError(task.exception)
                }
            }
    }

    /**
     * Navega al menú principal tras autenticarse.
     * finish() cierra esta pantalla de login para que el botón "atrás" no vuelva a ella.
     */
    private fun irAlMenu() {
        startActivity(Intent(this, MenuActivity::class.java))
        finish()
    }

    /** Activa o desactiva ambos botones a la vez (durante las peticiones a Firebase). */
    private fun setButtonsEnabled(enabled: Boolean) {
        binding.btnLogin.isEnabled = enabled
        binding.btnRegister.isEnabled = enabled
    }

    /** Traduce el error devuelto por Firebase al iniciar sesión y lo muestra al usuario. */
    private fun handleLoginError(exception: Exception?) {
        when (exception) {
            // El correo no corresponde a ninguna cuenta registrada.
            is FirebaseAuthInvalidUserException ->
                binding.tilEmail.error = getString(R.string.login_error_user_not_found)

            // Contraseña incorrecta (o credencial mal formada).
            is FirebaseAuthInvalidCredentialsException ->
                binding.tilPassword.error = getString(R.string.login_error_wrong_password)

            // Resto de errores (sin conexión, etc.): mostramos el mensaje de Firebase.
            else -> {
                val msg = exception?.localizedMessage ?: "desconocido"
                Toast.makeText(
                    this,
                    getString(R.string.login_failed, msg),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    /** Traduce el error devuelto por Firebase al registrar y lo muestra al usuario. */
    private fun handleRegisterError(exception: Exception?) {
        when (exception) {
            // Ya existe una cuenta con ese correo.
            is FirebaseAuthUserCollisionException ->
                binding.tilEmail.error = getString(R.string.register_error_email_in_use)

            // La contraseña no cumple los requisitos de Firebase.
            is FirebaseAuthWeakPasswordException ->
                binding.tilPassword.error = getString(R.string.register_error_weak_password)

            // Resto de errores (sin conexión, etc.): mostramos el mensaje de Firebase.
            else -> {
                val msg = exception?.localizedMessage ?: "desconocido"
                Toast.makeText(
                    this,
                    getString(R.string.login_failed, msg),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    /**
     * Valida el correo y la contraseña antes de llamar a Firebase.
     * Muestra el error bajo el campo correspondiente y devuelve true solo si todo es correcto.
     */
    private fun validate(email: String, password: String): Boolean {
        // Limpia los errores de una validación anterior.
        binding.tilEmail.error = null
        binding.tilPassword.error = null

        var valid = true

        // Validación del correo: no vacío y con formato de email válido.
        when {
            email.isEmpty() -> {
                binding.tilEmail.error = getString(R.string.login_error_email_empty)
                valid = false
            }
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                binding.tilEmail.error = getString(R.string.login_error_email_invalid)
                valid = false
            }
        }

        // Validación de la contraseña: no vacía y mínimo 6 caracteres (requisito de Firebase).
        when {
            password.isEmpty() -> {
                binding.tilPassword.error = getString(R.string.login_error_password_empty)
                valid = false
            }
            password.length < 6 -> {
                binding.tilPassword.error = getString(R.string.login_error_password_short)
                valid = false
            }
        }

        return valid
    }
}
