package com.sistemaVidaAluno.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Aluno {
	
	@Id
	@GeneratedValue(strategy =  GenerationType. IDENTITY)
	private Long id;
	
	private String nome;
	
	private Integer idade;
	
	private String email;
	
	private String telefone;
	
	private String turma;
	
	private String status;

}
