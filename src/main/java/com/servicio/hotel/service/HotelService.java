package com.servicio.hotel.service;

import java.util.List;

import com.servicio.hotel.entity.Hotel;

public interface HotelService {

	Hotel create (Hotel hotel);
	
	List<Hotel> getAlListlHotel();
	
	Hotel getHotelId(String id);
	
	
}
