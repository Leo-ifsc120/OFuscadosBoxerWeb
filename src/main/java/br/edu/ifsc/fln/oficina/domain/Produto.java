package br.edu.ifsc.fln.oficina.domain;

import jakarta.persistence.*;

@Entity
public class Produto
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String descricao;
    private String codigoBarras;

    public Produto()
    {
    }

    public Integer getId()
    {
        return id;
    }

    public void setId(Integer id)
    {
        this.id = id;
    }

    public String getDsdescricao()
    {
        return descricao;
    }

    public void setDsdescricao(String dsdescricao)
    {
        this.descricao = dsdescricao;
    }

    public String getDscodigoBarras()
    {
        return codigoBarras;
    }

    public void setDscodigoBarras(String dscodigoBarras)
    {
        this.codigoBarras = dscodigoBarras;
    }

    @Override
    public boolean equals(Object o)
    {
        if(o == null || getClass() != o.getClass())
        {
            return false;
        }

        Produto produto = (Produto) o;
        return getId().equals(produto.getId());
    }

    @Override
    public int hashCode()
    {
        return getId().hashCode();
    }
}