package com.thy.practicar.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.thy.practicar.dtos.AptitudesResponseDto;
import com.thy.practicar.entities.Aptitudes;
import com.thy.practicar.repositories.AptitudesRepository;

@Service
public class AptitudesService {
	private AptitudesRepository aptitudesRepository;

	public AptitudesService(AptitudesRepository aptitudesRepository) {
		this.aptitudesRepository = aptitudesRepository;
	}

	public List<AptitudesResponseDto> buscarPorCurriculumId(Integer idCurriculum) {
		List<Aptitudes> aptitudes = aptitudesRepository.findByCurriculum_IdCurriculum(idCurriculum);
		List<AptitudesResponseDto> aptitudesConvertidas = new ArrayList<>();
			for(Aptitudes aptitud : aptitudes) {
				aptitudesConvertidas.add(convertirAptitudCogida(aptitud));
			}
				return aptitudesConvertidas;
	}

	public AptitudesResponseDto convertirAptitudCogida(Aptitudes convertirAptitud) {
		return new AptitudesResponseDto(
			convertirAptitud.getId_aptitudes(),
			convertirAptitud.getNombreAptitud()
		);
	}
}
