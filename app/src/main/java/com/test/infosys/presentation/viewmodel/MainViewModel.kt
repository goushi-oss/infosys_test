package com.test.infosys.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.test.infosys.data.model.LocationData
import com.test.infosys.data.model.POI
import com.test.infosys.domain.repository.SessionRepository
import com.test.infosys.domain.usecases.ProcessLocationUseCase

class MainViewModel(
    private val useCase: ProcessLocationUseCase,
    private val repository: SessionRepository
) : ViewModel() {

    private val _poiData = MutableLiveData<List<POI>>()
    val poiData: LiveData<List<POI>> = _poiData

    fun processLocation(
        location: LocationData,
        poiList: List<POI>
    ) {
        _poiData.value = useCase.execute(location, poiList)
    }

    fun getHistory(): List<List<POI>> {
        return repository.getHistory()
    }
}
