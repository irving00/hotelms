package com.servicio.hotelexceptions;

public class ResourceNotFoundException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ResourceNotFoundException() {
		super("Recurso no encontrado por el servidor");
	
	}
	
	public ResourceNotFoundException(String message) {
		super(message);
	}

}
