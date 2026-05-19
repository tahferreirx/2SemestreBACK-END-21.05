package com.sistemaVidaAluno.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Cursos {
	
	@Id
	@GeneratedValue(strategy =  GenerationType. IDENTITY)
	private Long id;
	
	private String nome;
	
	private String instituicao;
	
	private String cargaHoraria;
	
	private String area;
	
	private String nivel;
	
	private String status;

}
