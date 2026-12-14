package br.com.cinereview.model;
import jakarta.validation.constraints.*;
public class Analise {
 private Long id; private Filme filme;
 @NotBlank(message="Escreva sua análise.") @Size(max=3000) private String analise;
 @NotNull(message="Informe uma nota de 0 a 10.") @DecimalMin("0.0") @DecimalMax("10.0") private Double nota;
 public Analise(){}
 public Analise(Long id,Filme filme,String analise,Double nota){this.id=id;this.filme=filme;this.analise=analise;this.nota=nota;}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Filme getFilme(){return filme;} public void setFilme(Filme v){filme=v;}
 public String getAnalise(){return analise;} public void setAnalise(String v){analise=v;}
 public Double getNota(){return nota;} public void setNota(Double v){nota=v;}
}