package com.test.infosys.presentation.ui

import android.app.Activity
import android.os.Bundle
import com.test.infosys.R
import com.test.infosys.data.repository.SessionRepositoryImpl
import com.test.infosys.domain.filter.FilterFactory
import com.test.infosys.domain.usecases.ProcessLocationUseCase
import com.test.infosys.presentation.viewmodel.MainViewModel

class MainActivity : Activity() {

    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Example: car model fetched from vehicle system
        val carModel = "SEDAN"

        val filter = FilterFactory.getFilter(carModel)
        val repository = SessionRepositoryImpl()
        val useCase = ProcessLocationUseCase(filter, repository)

        viewModel = MainViewModel(useCase, repository)

        viewModel.poiData.observe(this) {
            // Update RecyclerView / UI
        }
    }
}
