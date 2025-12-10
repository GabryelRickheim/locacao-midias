package locacaomidias.controladores;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.json.*;
import locacaomidias.dao.LocacaoDAO;
import locacaomidias.dao.ExemplarDAO;
import locacaomidias.dao.ClienteDAO;
import locacaomidias.dao.ItemLocacaoDAO;
import locacaomidias.entidades.Locacao;
import locacaomidias.entidades.Exemplar;
import locacaomidias.entidades.Cliente;
import locacaomidias.entidades.ItemLocacao;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
@WebServlet( name = "LocacoesServlet", 
             urlPatterns = { "/processaLocacoes" } )
public class LocacoesServlet extends HttpServlet {

    protected void processRequest( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        
        String acao = request.getParameter( "acao" );
        RequestDispatcher disp = null;

        try ( LocacaoDAO dao = new LocacaoDAO();
              ClienteDAO daoCliente = new ClienteDAO();
              ItemLocacaoDAO daoItemLocacao = new ItemLocacaoDAO();
              ExemplarDAO daoExemplar = new ExemplarDAO(); ){

            if ( acao.equals( "inserir" ) ) {

                java.util.Date data = new java.util.Date();
                java.sql.Date dataInicio = new java.sql.Date(data.getTime());
                java.sql.Date dataFim = new java.sql.Date(data.getTime());
                boolean cancelada = false;
                int cliente = Utils.getInteger( request, "cliente" );
                String itensLocacao = request.getParameter( "itensLocacao" );

                JsonReader jsr = Json.createReader( 
                        new StringReader( itensLocacao ) );
                JsonArray jsaItensLocacao = jsr.readArray();

                Cliente c = daoCliente.obterPorId( cliente );

                Locacao l = new Locacao();

                l.setDataInicio( dataInicio );
                l.setDataFim( dataFim );
                l.setCancelada( cancelada );
                l.setCliente( c );

                Utils.validar( l, "id" );
                dao.salvar( l );

                for ( JsonValue jsv : jsaItensLocacao ) {
                    
                    JsonObject jso = jsv.asJsonObject();
                    
                    int exemplar = Utils.getInteger( jso.getString( "exemplar" ) );
                    Exemplar e = daoExemplar.obterPorId( exemplar );
                    e.setDisponivel(false);
                    
                    ItemLocacao il = new ItemLocacao();
                    il.setLocacao( l );
                    il.setExemplar( e );
                    il.setValor( e.getMidia().getClassificacao_interna().getValorAluguel() );

                    daoExemplar.atualizar( e );
                    daoItemLocacao.salvar( il );
                    
                }

                disp = request.getRequestDispatcher(
                        "/locacoes/listagem.jsp" );

            } else if ( acao.equals( "cancelar" ) ) {

                int id = Utils.getInteger( request, "id" );
                boolean cancelada = true;
                java.util.Date data = new java.util.Date();
                java.sql.Date dataFim = new java.sql.Date(data.getTime());

                Locacao l = dao.obterPorId( id );
                l.setCancelada( cancelada );
                l.setDataFim( dataFim );

                Utils.validar( l );
                dao.atualizar( l );

                for (ItemLocacao il : daoItemLocacao.obterPorIdLocacao(id)) {
                    Exemplar e = il.getExemplar();
                    e.setDisponivel(true);
                    daoExemplar.atualizar( e );
                }

                response.setContentType( "application/json;charset=UTF-8" );
                
                JsonObject jo = Json.createObjectBuilder()
                        .add( "status", "ok" )
                        .build();
                
                try ( PrintWriter out = response.getWriter() ) {
                    out.print( jo );
                }

            }

        } catch ( SQLException exc ) {
            disp = Utils.prepararDespachoErro( request, exc.getMessage() );
        }

        if ( disp != null ) {
            disp.forward( request, response );
        }
        
    }

    @Override
    protected void doGet( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        processRequest( request, response );
    }

    @Override
    protected void doPost( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        processRequest( request, response );
    }

    @Override
    public String getServletInfo() {
        return "LocacoesServlet";
    }

}
