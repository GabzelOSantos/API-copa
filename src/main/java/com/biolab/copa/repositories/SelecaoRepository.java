package com.biolab.copa.repositories;

import com.biolab.copa.entities.Selecao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Repository
public interface SelecaoRepository extends JpaRepository<Selecao, Long> {}
