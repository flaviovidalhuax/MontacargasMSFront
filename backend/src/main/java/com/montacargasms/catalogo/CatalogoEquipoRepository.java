package com.montacargasms.catalogo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatalogoEquipoRepository extends JpaRepository<CatalogoEquipo, Long> {
  List<CatalogoEquipo> findAllByOrderByIdAsc();

  List<CatalogoEquipo> findAllByTipoOrderByIdAsc(String tipo);
}
