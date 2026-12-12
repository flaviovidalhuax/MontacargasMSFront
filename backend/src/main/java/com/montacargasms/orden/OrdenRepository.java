package com.montacargasms.orden;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrdenRepository extends JpaRepository<OrdenServicio, Long> {

  @Query("select max(o.numeroOrden) from OrdenServicio o")
  Integer maxNumeroOrden();

  boolean existsByNumeroOrden(Integer numeroOrden);

  /** Busca por número de orden (coincidencia parcial) o por nombre de cliente. Vacío = las más recientes. */
  @Query("""
      select new com.montacargasms.orden.OrdenResumen(
        o.id, o.numeroOrden, o.empresa, o.fecha, o.marca, o.modelo, o.serie, o.estadoEquipo, o.tecnico, o.creadoEn)
      from OrdenServicio o
      where :q = ''
         or cast(o.numeroOrden as string) like concat('%', :q, '%')
         or lower(o.empresa) like lower(concat('%', :q, '%'))
      order by o.numeroOrden desc
      """)
  List<OrdenResumen> buscar(@Param("q") String q, Pageable pageable);
}
