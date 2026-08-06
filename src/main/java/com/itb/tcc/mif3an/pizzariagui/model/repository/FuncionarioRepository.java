package com.itb.tcc.mif3an.pizzariagui.model.repository;

import com.itb.tcc.mif3an.pizzariagui.model.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}
