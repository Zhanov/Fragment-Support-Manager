package com.example.project

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fragment1 = ExampleFirstFragment()
        binding.bntFirstFragment.setOnClickListener {
            supportFragmentManager.beginTransaction().add(binding.tvFragment.id, fragment1).commit()
        }
        val fragment2 = ExampleSecondFragment()
        binding.bntSecondFragment.setOnClickListener {
            supportFragmentManager.beginTransaction().add(binding.tvFragment.id, fragment2).commit()
        }

        binding.bntRemoveFragment.setOnClickListener {
            supportFragmentManager.beginTransaction().remove(fragment1).commit()
            supportFragmentManager.beginTransaction().remove(fragment2).commit()
        }
    }
}