package com.one.distance.event;



public record CourierLocationEvent(String eventId, String courierId, double lat, double lng, String timestamp) {}