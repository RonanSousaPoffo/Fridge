package dev.java10x.Fridge.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="food_table")
public class Food {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long ID;
    private String nome;
    private Integer quantidade;
    private LocalDateTime dataExpiracao;

    public Food() {
    }

    public Long getID() {
        return ID;
    }

    public Food(Long ID, String nome, Integer quantidade, LocalDateTime dataExpiracao) {
        this.ID = ID;
        this.nome = nome;
        this.quantidade = quantidade;
        this.dataExpiracao = dataExpiracao;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public LocalDateTime getDataExpiracao() {
        return dataExpiracao;
    }

    public void setDataExpiracao(LocalDateTime dataExpiracao) {
        this.dataExpiracao = dataExpiracao;
    }
}
