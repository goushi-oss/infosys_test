package com.test.infosys.domain.repository

import com.test.infosys.data.model.POI

interface SessionRepository {
    fun save(data: List<POI>)
    fun getHistory(): List<List<POI>>
}
