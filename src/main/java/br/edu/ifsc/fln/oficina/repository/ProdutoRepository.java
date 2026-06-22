package br.edu.ifsc.fln.oficina.repository;

import br.edu.ifsc.fln.oficina.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Integer>
{
}

