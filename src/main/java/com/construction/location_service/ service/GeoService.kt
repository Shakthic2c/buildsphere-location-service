package com.construction.location_service.service

interface GeoService {
    fun searchLocations(query: String?): MutableList<MutableMap<String?, Any?>?>?

    fun findNearbyLocations(
        latitude: Double,
        longitude: Double,
        radius: Double
    ): MutableList<MutableMap<String?, Any?>?>?

    fun reverseGeocode(
        latitude: Double,
        longitude: Double
    ): MutableMap<String?, Any?>?
}