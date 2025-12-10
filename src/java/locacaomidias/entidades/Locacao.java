package locacaomidias.entidades;

import jakarta.validation.constraints.NotNull;
import java.sql.Date;


/**
 *
 * @author Gabryel
 */
public class Locacao {

    @NotNull
    private int id;

    @NotNull
    private Date dataInicio;

    @NotNull
    private Date dataFim;

    @NotNull
    private boolean cancelada;

    @NotNull
    private Cliente cliente;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataFim() {
        return dataFim;
    }

    public void setDataFim(Date dataFim) {
        this.dataFim = dataFim;
    }

    public boolean isCancelada() {
        return cancelada;
    }

    public void setCancelada(boolean cancelada) {
        this.cancelada = cancelada;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    

}