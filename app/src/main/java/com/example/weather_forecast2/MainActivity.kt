package com.example.weather_forecast2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.weather_forecast2.databinding.ActivityMainBinding
import com.example.weather_forecast2.ui.WeatherUiState
import com.example.weather_forecast2.ui.WeatherViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        viewModel.fetchWeather("135.5023,34.6937")

        lifecycleScope.launch {
            viewModel.uiState.collect { uiState ->
                when (uiState) {
                    is WeatherUiState.Loading -> {
                        binding.textView.text = "Loading..."
                    }
                    is WeatherUiState.Success -> {
                        val result = uiState.weatherList.joinToString("\n") { weather ->
                            val type = if (weather.type == "observation") "実況" else "予報"
                            val date = weather.date.let {
                                "${it.substring(0, 4)}年${it.substring(4, 6)}月${it.substring(6, 8)}日 ${it.substring(8, 10)}:${it.substring(10, 12)}"
                            }
                            "$type $date : ${weather.rainfall}mm"
                        }
                        binding.textView.text = result
                    }
                    is WeatherUiState.Error -> {
                        binding.textView.text = "エラーが発生しました : ${uiState.message}"
                    }
                }
            }
        }
    }
}