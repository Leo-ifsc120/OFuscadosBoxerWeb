package br.edu.ifsc.fln.oficina.repository;

import br.edu.ifsc.fln.oficina.domain.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Integer>
{
}

