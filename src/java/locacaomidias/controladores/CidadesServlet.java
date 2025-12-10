package locacaomidias.controladores;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import locacaomidias.dao.CidadeDAO;
import locacaomidias.dao.EstadoDAO;
import locacaomidias.entidades.Cidade;
import locacaomidias.entidades.Estado;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
@WebServlet( name = "CidadesServlet", 
             urlPatterns = { "/processaCidades" } )
public class CidadesServlet extends HttpServlet {

    protected void processRequest( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        
        String acao = request.getParameter( "acao" );
        RequestDispatcher disp = null;

        try ( CidadeDAO daoCidade = new CidadeDAO();
              EstadoDAO daoEstado = new EstadoDAO() ){

            if ( acao.equals( "inserir" ) ) {

                String nome = request.getParameter( "nome" );
                int estado = Utils.getInteger( request, "estado" );

                Estado e = daoEstado.obterPorId( estado );

                Cidade c = new Cidade();
                c.setNome( nome );
                c.setEstado( e );

                Utils.validar( c, "id" );
                daoCidade.salvar( c );
                disp = request.getRequestDispatcher(
                        "/cidades/listagem.jsp" );

            } else if ( acao.equals( "alterar" ) ) {

                int id = Utils.getInteger( request, "id" );
                String nome = request.getParameter( "nome" );
                int estado = Utils.getInteger( request, "estado" );

                Estado e = daoEstado.obterPorId( estado );

                Cidade c = daoCidade.obterPorId( id );
                c.setNome( nome );
                c.setEstado( e );

                Utils.validar( c );
                daoCidade.atualizar( c );
                disp = request.getRequestDispatcher(
                        "/cidades/listagem.jsp" );

            } else if ( acao.equals( "excluir" ) ) {

                int id = Utils.getInteger( request, "id" );
                Cidade c = daoCidade.obterPorId( id );

                daoCidade.excluir( c );
                disp = request.getRequestDispatcher(
                        "/cidades/listagem.jsp" );

            } else {
                
                int id = Utils.getInteger( request, "id" );
                Cidade c = daoCidade.obterPorId( id );
                request.setAttribute( "cidade", c );
                
                if ( acao.equals( "prepararAlteracao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/cidades/alterar.jsp" );
                } else if ( acao.equals( "prepararExclusao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/cidades/excluir.jsp" );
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
        return "CidadesServlet";
    }

}
