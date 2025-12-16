package com.test.infosys.domain.filter

object FilterFactory {
    fun getFilter(carModel: String): LocationFilter =
        when (carModel) {
            "SUV" -> SuvFilter()
            "SEDAN" -> SedanFilter()
            else -> SedanFilter()
        }
}
