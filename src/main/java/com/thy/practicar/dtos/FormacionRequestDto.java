package com.thy.practicar.dtos;

import java.time.LocalDate;

public record FormacionRequestDto(
	Integer id_formacion,
	String titulo,
	String lugarCursado,
	LocalDate inicioFecha,
	LocalDate finFecha
) {}
