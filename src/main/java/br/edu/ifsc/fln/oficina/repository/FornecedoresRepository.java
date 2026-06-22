package br.edu.ifsc.fln.oficina.repository;

import br.edu.ifsc.fln.oficina.domain.Fornecedores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FornecedoresRepository extends JpaRepository<Fornecedores, Integer>
{
}

