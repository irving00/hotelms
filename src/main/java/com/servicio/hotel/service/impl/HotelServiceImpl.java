package com.servicio.hotel.service.impl;

import java.lang.module.ResolutionException;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import com.servicio.hotel.entity.Hotel;
import com.servicio.hotel.repository.HotelRepository;
import com.servicio.hotel.service.HotelService;
import com.servicio.hotelexceptions.ResourceNotFoundException;

@Service
public class HotelServiceImpl implements HotelService{

	@Autowired
	private HotelRepository hotelRepository;
	
	@Override
	public Hotel create(Hotel hotel) {
		String hotelId =UUID.randomUUID().toString();
		hotel.setId(hotelId);
		return hotelRepository.save(hotel);
		
	}

	@Override
	public List<Hotel> getAlListlHotel() {
	
		return hotelRepository.findAll();
		
	}

	@Override
	public Hotel getHotelId(String id) {
	    return hotelRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Hotel no encontrado con el id: " + id));
	}

}
