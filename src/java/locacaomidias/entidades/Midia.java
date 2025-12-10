/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package locacaomidias.entidades;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


/**
 *
 * @author Gabryel
 */
public class Midia {

    @NotNull
    private int id;

    @NotNull
    @Size(min = 1, max = 100)
    private String titulo;

    @NotNull
    @Size(min = 1, max = 100)
    private String anoLancamento;

    @NotNull
    @Size(min = 1, max = 13)
    private String codigoBarras;

    @NotNull
    private int duracaoEmMinutos;

    @NotNull
    private Ator atorPrincipal;

    @NotNull
    private Ator atorCoadjuvante;

    @NotNull
    private Genero genero;

    @NotNull
    private ClassificacaoEtaria classificacao_etaria;

    @NotNull
    private Tipo tipo;

    @NotNull
    private ClassificacaoInterna classificacao_interna;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(String anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public Ator getAtorPrincipal() {
        return atorPrincipal;
    }

    public void setAtorPrincipal(Ator atorPrincipal) {
        this.atorPrincipal = atorPrincipal;
    }

    public Ator getAtorCoadjuvante() {
        return atorCoadjuvante;
    }

    public void setAtorCoadjuvante(Ator atorCoadjuvante) {
        this.atorCoadjuvante = atorCoadjuvante;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public ClassificacaoEtaria getClassificacao_etaria() {
        return classificacao_etaria;
    }

    public void setClassificacao_etaria(ClassificacaoEtaria classificacao_etaria) {
        this.classificacao_etaria = classificacao_etaria;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public ClassificacaoInterna getClassificacao_interna() {
        return classificacao_interna;
    }

    public void setClassificacao_interna(ClassificacaoInterna classificacao_interna) {
        this.classificacao_interna = classificacao_interna;
    }

}
