package com.thy.practicar.controllers;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.thy.practicar.entities.Alumno;
import com.thy.practicar.services.AlumnoService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	private AlumnoService alumnoService;
	
	public LoginController(AlumnoService alumnoService) {
		this.alumnoService = alumnoService;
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
		Alumno alumnoCogido = alumnoService.buscarAlumno(usuario, contrasenia);
			String nombreUsuarioCogido = alumnoCogido.getUsuario();
			String contraseñaUsuarioCogida = alumnoCogido.getContrasenia();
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

		if(nombreUsuarioCogido.equals(usuario) && contraseñaUsuarioCogida.equals(contrasenia)){
				return "/Curriculum";
		}
		else {
			return "/Login";
		}
	}
}
