package com.sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemaVidaAluno.Entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long>{

}
