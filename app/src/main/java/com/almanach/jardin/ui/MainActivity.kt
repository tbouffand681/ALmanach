package com.almanach.jardin.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.almanach.jardin.R

class MainActivity : AppCompatActivity() {

    val viewModel: PlantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Insérer les plantes par défaut au premier lancement
        viewModel.populateDefaultsIfNeeded()

        // Charger le fragment liste au premier démarrage uniquement
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LibraryFragment())
                .commit()
        }
    }
}
