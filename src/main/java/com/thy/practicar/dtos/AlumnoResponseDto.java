package com.thy.practicar.dtos;

import java.time.LocalDate;

public record AlumnoResponseDto(
	Integer idUsuario,
	String alumnoDni,
	String usuario,
	String contrasenia,
	String nombre,
	String apellidos,
	int edad,
	LocalDate fechaDeNacimiento
) {}