package com.test.infosys.domain.filter

import com.test.infosys.data.model.LocationData
import com.test.infosys.data.model.POI

class SedanFilter : LocationFilter {
    override fun filter(
        location: LocationData,
        poiList: List<POI>
    ): List<POI> {
        return poiList.filter { it.distanceMeters <= 3000 }
    }
}
