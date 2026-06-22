package br.edu.ifsc.fln.oficina.repository;

import br.edu.ifsc.fln.oficina.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer>
{
}

