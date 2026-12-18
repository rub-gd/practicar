package com.thy.practicar.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.thy.practicar.dtos.FormacionComplementariaResponseDto;
import com.thy.practicar.entities.FormacionComplementaria;
import com.thy.practicar.repositories.FormacionComplementariaRepository;

@Service
public class FormacionComplementariaService {
	private FormacionComplementariaRepository formacionComplementariaRepository;
	
	public FormacionComplementariaService(FormacionComplementariaRepository formacionComplementariaRepository) {
		this.formacionComplementariaRepository = formacionComplementariaRepository;
	}
	
	public List<FormacionComplementariaResponseDto> buscarFormacionesComplementariasPorIdCurriculum(Integer id_curriculum){
		List<FormacionComplementaria> formacionesComplementarias = formacionComplementariaRepository.findByCurriculum_IdCurriculum(id_curriculum);
		List<FormacionComplementariaResponseDto> formacionesComplementariasConvertidas = new ArrayList<>();
			for(FormacionComplementaria formacionComplementaria : formacionesComplementarias) {
				formacionesComplementariasConvertidas.add(convertirFormacionComplementariaCogida(formacionComplementaria));
			}
				return formacionesComplementariasConvertidas;
	}
	
	public FormacionComplementariaResponseDto convertirFormacionComplementariaCogida(FormacionComplementaria formacionComplementariaCogida) {
		return new FormacionComplementariaResponseDto(
			formacionComplementariaCogida.getId_formacionComplementaria(),
			formacionComplementariaCogida.getTituloComplementaria(),
			formacionComplementariaCogida.getLugarCursadoComplementaria(),
			formacionComplementariaCogida.getInicioFechaComplementaria(),
			formacionComplementariaCogida.getFinFechaComplementaria()
		);
	}
}
