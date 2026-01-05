package com.servicio.hotel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "hotel")
public class Hotel {
	
	@Id
	@Column(name = "id")
	private String Id;
	
	@Column(name = "nombre", length=20)
	private String nombre;
	
	@Column(name = "informacion")
	private String informacion;
	
	@Column(name = "ubicacion")
	private String ubicacion;
	

}
