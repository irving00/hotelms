package com.servicio.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.servicio.hotel.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String> {

}
