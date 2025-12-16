package com.test.infosys.domain.usecases

import com.test.infosys.data.model.LocationData
import com.test.infosys.data.model.POI
import com.test.infosys.domain.filter.LocationFilter
import com.test.infosys.domain.repository.SessionRepository

class ProcessLocationUseCase(
    private val filter: LocationFilter,
    private val repository: SessionRepository
) {

    fun execute(
        location: LocationData,
        poiList: List<POI>
    ): List<POI> {
        val filtered = filter.filter(location, poiList)
        repository.save(filtered)
        return filtered
    }
}
