package com.sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemaVidaAluno.Entity.Tarefas;

public interface TarefasRepository extends JpaRepository<Tarefas, Long>{

}
