/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package locacaomidias.entidades;

import jakarta.validation.constraints.NotNull;

/**
 *
 * @author Gabryel
 */
public class Exemplar {
    
    @NotNull
    private int codigo_interno;
    
    @NotNull
    private boolean disponivel;
            
    @NotNull
    private Midia midia;

    public int getCodigo_interno() {
        return codigo_interno;
    }

    public void setCodigo_interno(int codigo_interno) {
        this.codigo_interno = codigo_interno;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Midia getMidia() {
        return midia;
    }

    public void setMidia(Midia midia) {
        this.midia = midia;
    }
    
    
    
}
