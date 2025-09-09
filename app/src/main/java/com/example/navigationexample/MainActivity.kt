package com.example.navigationexample

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.navigationexample.databinding.ActivityMainBinding



class MainActivity : AppCompatActivity() {
    // bikin parameter binding
    private lateinit var binding: ActivityMainBinding

    private val launcherToThirdActivity = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
            result ->
        if (result.resultCode == Activity.RESULT_OK){
            val data = result.data

            val nama = data?.getStringExtra("new_name")

            // update text dengan new name
            binding.helloWorld.text = " Updated Second Activity, $nama"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

            // agar ui muncul
        // set content dengan binding.root
        setContentView(binding.root)
        // ahndle ui interaction & render data
        with(binding) {

            helloWorld.text = "Selamat Siang"

            btnButton.setOnClickListener {
                // buat intent
                var intentToSecondActivity = Intent(this@MainActivity, SecondActivity::class.java)

                intentToSecondActivity.putExtra("name", "larasati ayu gantari")
                startActivity(intentToSecondActivity)
            }

            // handle btn to third activity
            btnToButton3.setOnClickListener {
               // yagn bikin mainactivity
                val intentToThirdActivity = Intent(this@MainActivity, ThirdActivity::class.java)

                // panggil launcher
                launcherToThirdActivity.launch(intentToThirdActivity)
            }
            }





    }
}