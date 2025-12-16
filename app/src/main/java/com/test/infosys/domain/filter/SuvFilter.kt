package com.test.infosys.domain.filter

import com.test.infosys.data.model.LocationData
import com.test.infosys.data.model.POI

class SuvFilter : LocationFilter {
    override fun filter(
        location: LocationData,
        poiList: List<POI>
    ): List<POI> {
        return poiList.filter { it.distanceMeters <= 5000 }
    }
}
