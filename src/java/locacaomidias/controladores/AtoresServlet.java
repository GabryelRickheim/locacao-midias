package locacaomidias.controladores;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import locacaomidias.dao.AtorDAO;
import locacaomidias.entidades.Ator;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
@WebServlet( name = "AtoresServlet", 
             urlPatterns = { "/processaAtores" } )
public class AtoresServlet extends HttpServlet {

    protected void processRequest( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        
        String acao = request.getParameter( "acao" );
        RequestDispatcher disp = null;
        
        try ( AtorDAO daoAtor = new AtorDAO(); ) {

            if ( acao.equals( "inserir" ) ) {

                String nome = request.getParameter( "nome" );
                String sobrenome = request.getParameter( "sobrenome" );
                String dataEstreia = request.getParameter( "dataEstreia" );
                
                Ator a = new Ator();
                a.setNome( nome );
                a.setSobrenome( sobrenome );
                a.setDataEstreia( Utils.getDate( dataEstreia ) );

                Utils.validar( a, "id" );
                daoAtor.salvar( a );
                disp = request.getRequestDispatcher(
                        "/atores/listagem.jsp" );

            } else if ( acao.equals( "alterar" ) ) {

                int id = Utils.getInteger( request, "id" );
                String nome = request.getParameter( "nome" );
                String sobrenome = request.getParameter( "sobrenome" );
                String dataEstreia = request.getParameter( "dataEstreia" );

                Ator a = daoAtor.obterPorId( id );
                a.setNome( nome );
                a.setSobrenome( sobrenome );
                a.setDataEstreia( Utils.getDate( dataEstreia ) );

                Utils.validar( a );
                daoAtor.atualizar( a );
                disp = request.getRequestDispatcher(
                        "/atores/listagem.jsp" );

            } else if ( acao.equals( "excluir" ) ) {

                int id = Utils.getInteger( request, "id" );
                Ator a = daoAtor.obterPorId( id );

                daoAtor.excluir( a );
                disp = request.getRequestDispatcher(
                        "/atores/listagem.jsp" );

            } else {
                
                int id = Utils.getInteger( request, "id" );
                Ator a = daoAtor.obterPorId( id );
                request.setAttribute( "ator", a );
                
                if ( acao.equals( "prepararAlteracao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/atores/alterar.jsp" );
                } else if ( acao.equals( "prepararExclusao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/atores/excluir.jsp" );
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
        return "AtoresServlet";
    }

}
