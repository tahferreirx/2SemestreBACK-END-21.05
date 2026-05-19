package com.sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemaVidaAluno.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
	
	Usuario findByEmail(String email);

}
