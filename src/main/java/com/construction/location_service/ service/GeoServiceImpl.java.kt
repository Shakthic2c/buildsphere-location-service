package com.construction.location_service.service

import org.springframework.stereotype.Service

@Service
class GeoServiceImpl : GeoService {
    override fun searchLocations(query: String?): MutableList<MutableMap<String?, Any?>?>? {
        return mutableListOf<MutableMap<String?, Any?>?>()
    }

    override fun findNearbyLocations(
        latitude: Double,
        longitude: Double,
        radius: Double
    ): MutableList<MutableMap<String?, Any?>?>? {
        return mutableListOf<MutableMap<String?, Any?>?>()
    }

    override fun reverseGeocode(
        latitude: Double,
        longitude: Double
    ): MutableMap<String?, Any?>? {
        return mutableMapOf<String?, Any?>()
    }
}