package com.test.infosys.data.repository

import com.test.infosys.data.model.POI
import com.test.infosys.domain.repository.SessionRepository

class SessionRepositoryImpl : SessionRepository {

    private val sessionData = mutableListOf<List<POI>>()

    override fun save(data: List<POI>) {
        sessionData.add(data)
    }

    override fun getHistory(): List<List<POI>> = sessionData
}
