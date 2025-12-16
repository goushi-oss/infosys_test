package com.test.infosys.domain.filter

import com.test.infosys.data.model.LocationData
import com.test.infosys.data.model.POI

interface LocationFilter {
    fun filter(
        location: LocationData,
        poiList: List<POI>
    ): List<POI>
}
