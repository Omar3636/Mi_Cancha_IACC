package com.example.omar_alvarado_20251130

import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CamaraActivity : AppCompatActivity() {

    private lateinit var imgPreview: ImageView
    private lateinit var txtEstado: TextView
    private var currentPhotoPath: String? = null

    private val tomarFotoInicializar = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val imageBitmap = result.data?.extras?.get("data") as? Bitmap
            if (imageBitmap != null) {
                imgPreview.setImageBitmap(imageBitmap)

                guardarFotoEnGaleria(imageBitmap)

                txtEstado.text = "Foto guardada en galería"
                Toast.makeText(this, "Foto del jugador guardada!", Toast.LENGTH_SHORT).show()
            } else {
                currentPhotoPath?.let { path ->
                    val bitmap = android.graphics.BitmapFactory.decodeFile(path)
                    bitmap?.let {
                        imgPreview.setImageBitmap(it)
                        guardarFotoEnGaleria(it)
                    }
                }
            }
        } else {
            Toast.makeText(this, "Foto cancelada", Toast.LENGTH_SHORT).show()
        }
    }

    private val solicitarPermisoInicializador = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            abrirCamara()
        } else {
            Toast.makeText(this, "Se necesita permiso de cámara", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_camara)

        imgPreview = findViewById(R.id.imgPreview)
        txtEstado = findViewById(R.id.txtEstado)

        findViewById<Button>(R.id.btnTomarFoto).setOnClickListener {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                abrirCamara()
            } else {
                solicitarPermisoInicializador.launch(android.Manifest.permission.CAMERA)
            }
        }
    }

    private fun abrirCamara() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (intent.resolveActivity(packageManager) != null) {
            tomarFotoInicializar.launch(intent)
        } else {
            Toast.makeText(this, "No hay app de cámara disponible", Toast.LENGTH_SHORT).show()
        }
    }

    private fun guardarFotoEnGaleria(bitmap: Bitmap) {
        try {
            // Para Android 10+ en API 29+ se usa MediaStore
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                guardarConMediaStore(bitmap)
            } else {
                // Para versiones anteriores se usa almacenamiento externo
                guardarEnAlmacenamientoExterno(bitmap)
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error al guardar foto: ${e.message}", Toast.LENGTH_LONG).show()
            e.printStackTrace()
        }
    }

    private fun guardarConMediaStore(bitmap: Bitmap) {
        val fecha = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val nombreArchivo = "Jugador_Futbolito_$fecha.jpg"

        val contentValues = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, nombreArchivo)
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/FutbolitoApp")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                put(MediaStore.Images.Media.IS_PENDING, 1)
            }
        }

        val uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)

        uri?.let { imageUri ->
            try {
                contentResolver.openOutputStream(imageUri)?.use { outputStream ->
                    if (bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStream)) {
                        Toast.makeText(this, "Foto guardada en: $nombreArchivo", Toast.LENGTH_LONG).show()

                        val mediaScanIntent = Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE)
                        mediaScanIntent.data = imageUri
                        sendBroadcast(mediaScanIntent)
                    }
                }

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    contentValues.clear()
                    contentValues.put(MediaStore.Images.Media.IS_PENDING, 0)
                    contentResolver.update(imageUri, contentValues, null, null)
                }

            } catch (e: Exception) {
                Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
            }
        } ?: run {
            Toast.makeText(this, "Error al crear archivo", Toast.LENGTH_SHORT).show()
        }
    }

     // Método para versiones anteriores a Android 10. Agregando compatibilidad
    private fun guardarEnAlmacenamientoExterno(bitmap: Bitmap) {
        val fecha = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val nombreArchivo = "Mi_Cancha_$fecha.jpg"

        val directorio = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)
        val carpetaFutbolito = File(directorio, "MiCanchaApp")

        if (!carpetaFutbolito.exists()) {
            carpetaFutbolito.mkdirs()
        }

        val archivo = File(carpetaFutbolito, nombreArchivo)

        try {
            FileOutputStream(archivo).use { outputStream ->
                if (bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStream)) {
                    Toast.makeText(this, "Foto guardada en: ${archivo.absolutePath}", Toast.LENGTH_LONG).show()

                    val mediaScanIntent = Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE)
                    mediaScanIntent.data = Uri.fromFile(archivo)
                    sendBroadcast(mediaScanIntent)
                }
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

}