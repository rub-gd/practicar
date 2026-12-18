package com.thy.practicar.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.thy.practicar.dtos.FormacionResponseDto;
import com.thy.practicar.entities.Formacion;
import com.thy.practicar.repositories.FormacionRepository;

@Service
public class FormacionService {
	private FormacionRepository formacionRepository;
	
	public FormacionService(FormacionRepository formacionRepository) {
		this.formacionRepository = formacionRepository;
	}
	
	public List<FormacionResponseDto> buscarFormacionesPorIdCurriculum(Integer id_curriculum){
		List<Formacion> formaciones = formacionRepository.findByCurriculum_IdCurriculum(id_curriculum);
		List<FormacionResponseDto> formacionesConvertidas = new ArrayList<>();
			for(Formacion formacion : formaciones) {
				formacionesConvertidas.add(convertirFormacionCogida(formacion));
			}
				return formacionesConvertidas;
	}
	
	public FormacionResponseDto convertirFormacionCogida(Formacion formacionCogida) {
		return new FormacionResponseDto(
			formacionCogida.getId_formacion(),
			formacionCogida.getTitulo(),
			formacionCogida.getLugarCursado(),
			formacionCogida.getInicioFecha(),
			formacionCogida.getFinFecha()
		);
	}
}
