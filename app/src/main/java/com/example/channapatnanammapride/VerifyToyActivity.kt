package com.example.channapatnanammapride

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore

class VerifyToyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify)

        var db: FirebaseFirestore? = null
        try {
            db = FirebaseFirestore.getInstance()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Firebase not initialized. Check your google-services.json", Toast.LENGTH_LONG).show()
        }

        val input = findViewById<EditText>(R.id.editToyId)
        val btn = findViewById<Button>(R.id.btnCheck)

        val name = findViewById<TextView>(R.id.txtName)
        val artisan = findViewById<TextView>(R.id.txtArtisan)
        val story = findViewById<TextView>(R.id.txtStory)
        val image = findViewById<ImageView>(R.id.imgToy)

        btn.setOnClickListener {
            val toyId = input.text.toString()
            
            // Hide keyboard safely
            try {
                val imm = getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
                input.windowToken?.let { token ->
                    imm.hideSoftInputFromWindow(token, 0)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

            if (toyId.isEmpty()) {
                Toast.makeText(this, "Please enter a Toy ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (db == null) {
                // Fallback to local data if Firebase fails
                val found = com.example.channapatnanammapride.utils.DataRepository.getArtisanByToyId(toyId)
                if (found != null) {
                    name.text = found.name
                    artisan.text = found.experience
                    story.text = found.about
                    Glide.with(this).load(found.imageUrl).into(image)
                } else {
                    Toast.makeText(this, "Toy not found locally", Toast.LENGTH_SHORT).show()
                }
                return@setOnClickListener
            }

            db.collection("toys").document(toyId).get()
                .addOnSuccessListener { doc ->
                    if (isFinishing || isDestroyed) return@addOnSuccessListener
                    
                    if (doc.exists()) {
                        name.text = doc.getString("name")
                        artisan.text = doc.getString("artisan")
                        story.text = doc.getString("story")

                        Glide.with(this)
                            .load(doc.getString("image"))
                            .into(image)
                    } else {
                        Toast.makeText(this, "Toy not found", Toast.LENGTH_SHORT).show()
                    }
                }
                .addOnFailureListener {
                    if (isFinishing || isDestroyed) return@addOnFailureListener
                    Toast.makeText(this, "Error fetching data", Toast.LENGTH_SHORT).show()
                }
        }
    }
}