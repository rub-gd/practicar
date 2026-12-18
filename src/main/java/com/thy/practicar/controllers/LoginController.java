package com.thy.practicar.controllers;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.thy.practicar.dtos.AlumnoResponseDto;
import com.thy.practicar.entities.Curriculum;
import com.thy.practicar.services.AlumnoService;
import com.thy.practicar.services.AptitudesService;
import com.thy.practicar.services.CurriculumService;
import com.thy.practicar.services.FormacionComplementariaService;
import com.thy.practicar.services.FormacionService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	private AlumnoService alumnoService;
	private CurriculumService curriculumService;
	private AptitudesService aptitudesService;
	private FormacionService formacionService;
	private FormacionComplementariaService formacionComplementariaService;
	
	public LoginController(AlumnoService alumnoService, CurriculumService curriculumService, AptitudesService aptitudesService, FormacionService formacionService, FormacionComplementariaService formacionComplementariaService) {
		this.alumnoService = alumnoService;
		this.curriculumService = curriculumService;
		this.aptitudesService = aptitudesService;
		this.formacionService = formacionService;
		this.formacionComplementariaService = formacionComplementariaService;
	}
	
	@GetMapping("/")
	public String mostrarPantalla(HttpSession sesion) {
		return "redirect: /Login";
	}
	
	@GetMapping("/Login")
	public String cogerDatos(Model modelo) {
		modelo.addAttribute("usuario", "");
		modelo.addAttribute("contrasenia", "");
			return "/Login";
	}
	
	@PostMapping("/Login")
	public String guardarNombre(@RequestParam("usuario") String usuario, @RequestParam("contrasenia") String contrasenia, Model modelo) {
		AlumnoResponseDto alumnoCogido = alumnoService.buscarAlumno(usuario, contrasenia);
			Integer idUsuarioCogido = alumnoCogido.getIdUsuario();
			String nombreUsuarioCogido = alumnoCogido.getUsuario();
			String contraseniaUsuarioCogida = alumnoCogido.getContrasenia();
			String dniCogido = alumnoCogido.getAlumnoDni();
			String nombreAlumnoCogido = alumnoCogido.getNombre();
			String apellidosAlumnoCogido = alumnoCogido.getApellidos();
			Integer edadCogida = alumnoCogido.getEdad();
			LocalDate fechaNacimientoCogida = alumnoCogido.getFechaDeNacimiento();
				modelo.addAttribute("dni", dniCogido);
				modelo.addAttribute("usuario", nombreUsuarioCogido);
				modelo.addAttribute("nombre", nombreAlumnoCogido);
				modelo.addAttribute("apellidos", apellidosAlumnoCogido);
				modelo.addAttribute("edad", edadCogida);
				modelo.addAttribute("fechaDeNacimiento", fechaNacimientoCogida);

		if(nombreUsuarioCogido.equals(usuario) && contraseniaUsuarioCogida.equals(contrasenia)){
			Curriculum curriculum = curriculumService.buscarPorAlumnoIdUsuario(idUsuarioCogido);
				Integer idDelCurriculum = curriculum.getIdCurriculum();
					modelo.addAttribute("aptitudes", aptitudesService.buscarPorCurriculumId(idDelCurriculum));
					modelo.addAttribute("formaciones", formacionService.buscarFormacionesPorIdCurriculum(idDelCurriculum));
					modelo.addAttribute("formacionesComplementarias", formacionComplementariaService.buscarFormacionesComplementariasPorIdCurriculum(idDelCurriculum));
						return "/Curriculum";
		}
		else {
			return "/Login";
		}
	}
}
