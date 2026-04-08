package com.example.taskxp.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.taskxp.R
import com.example.taskxp.ui.main.fragments.AboutFragment
import com.example.taskxp.ui.main.fragments.HomeFragment
import com.example.taskxp.ui.profile.ProfileActivity
import com.example.taskxp.ui.task.TaskListActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnShowHome: Button
    private lateinit var btnShowAbout: Button
    private lateinit var btnOpenTasks: Button
    private lateinit var btnOpenProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnShowHome = findViewById(R.id.btnShowHome)
        btnShowAbout = findViewById(R.id.btnShowAbout)
        btnOpenTasks = findViewById(R.id.btnOpenTasks)
        btnOpenProfile = findViewById(R.id.btnOpenProfile)

        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
        }

        btnShowHome.setOnClickListener {
            replaceFragment(HomeFragment())
        }

        btnShowAbout.setOnClickListener {
            replaceFragment(AboutFragment())
        }

        btnOpenTasks.setOnClickListener {
            val intent = Intent(this, TaskListActivity::class.java)
            startActivity(intent)
        }

        btnOpenProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }

    private fun replaceFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}