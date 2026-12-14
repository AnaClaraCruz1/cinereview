package br.com.cinereview.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "analises")
public class Analise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "filme_id", nullable = false)
    @JsonBackReference
    private Filme filme;

    @NotBlank(message = "Escreva sua análise.")
    @Size(max = 3000)
    private String analise;

    @NotNull(message = "Informe uma nota de 0 a 10.")
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double nota;

    public Analise() {
    }

    public Analise(Long id, Filme filme, String analise, Double nota) {
        this.id = id;
        this.filme = filme;
        this.analise = analise;
        this.nota = nota;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    @JsonProperty(value = "filmeId", access = JsonProperty.Access.READ_ONLY)
    public Long getFilmeId() { return filme == null ? null : filme.getId(); }
    public Filme getFilme() { return filme; }
    public void setFilme(Filme filme) { this.filme = filme; }
    public String getAnalise() { return analise; }
    public void setAnalise(String analise) { this.analise = analise; }
    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }
}
