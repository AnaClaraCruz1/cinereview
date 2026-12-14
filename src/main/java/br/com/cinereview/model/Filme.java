package br.com.cinereview.model;
import jakarta.validation.constraints.*;
public class Filme {
 private Long id;
 @NotBlank(message="Informe o título.") @Size(max=120) private String titulo;
 @NotBlank(message="Informe a sinopse.") @Size(max=2000) private String sinopse;
 @NotBlank(message="Informe o gênero.") @Size(max=60) private String genero;
 @NotNull(message="Informe o ano.") @Min(1888) @Max(2100) private Integer anoLancamento;
 public Filme() {}
 public Filme(Long id,String titulo,String sinopse,String genero,Integer anoLancamento){this.id=id;this.titulo=titulo;this.sinopse=sinopse;this.genero=genero;this.anoLancamento=anoLancamento;}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getTitulo(){return titulo;} public void setTitulo(String v){titulo=v;}
 public String getSinopse(){return sinopse;} public void setSinopse(String v){sinopse=v;}
 public String getGenero(){return genero;} public void setGenero(String v){genero=v;}
 public Integer getAnoLancamento(){return anoLancamento;} public void setAnoLancamento(Integer v){anoLancamento=v;}
}