package br.edu.ifsc.fln.oficina.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;


@Entity
public class Cliente
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String descricao;
    private String telefone;
    private String email;
    private String cpfCnpj;

    @JsonIgnore
    @OneToMany(mappedBy = "cliente")
    private List<Veiculo> veiculos;

    public Cliente()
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

    public String getNome()
    {
        return nome;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public String getDescricao()
    {
        return descricao;
    }

    public void setDescricao(String descricao)
    {
        this.descricao = descricao;
    }

    public String getTelefone()
    {
        return telefone;
    }

    public void setTelefone(String telefone)
    {
        this.telefone = telefone;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getCpfCnpj()
    {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj)
    {
        this.cpfCnpj = cpfCnpj;
    }

    public List<Veiculo> getVeiculos()
    {
        return veiculos;
    }

    public void setVeiculos(List<Veiculo> veiculos)
    {
        this.veiculos = veiculos;
    }

    @Override
    public boolean equals(Object o)
    {
        if(o == null || getClass() != o.getClass())
        {
            return false;
        }

        Cliente cliente = (Cliente) o;
        return getId().equals(cliente.getId());
    }

    @Override
    public int hashCode()
    {
        return getId().hashCode();
    }
}