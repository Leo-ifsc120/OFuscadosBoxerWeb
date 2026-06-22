package br.edu.ifsc.fln.oficina.domain;

import jakarta.persistence.*;

import java.util.List;


@Entity
public class Servico
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String descricao;
    private String status;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    private Veiculo veiculo;


    public Servico()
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

    public String getInStatus()
    {
        return status;
    }

    public void setInStatus(String status)
    {
        this.status = status;
    }

    public String getDescricao()
    {
        return descricao;
    }

    public void setDescricao(String descricao)
    {
        this.descricao = descricao;
    }

    @Override
    public boolean equals(Object o)
    {
        if(o == null || getClass() != o.getClass())
        {
            return false;
        }

        Servico servico = (Servico) o;
        return getId().equals(servico.getId());
    }

    @Override
    public int hashCode()
    {
        return getId().hashCode();
    }
}