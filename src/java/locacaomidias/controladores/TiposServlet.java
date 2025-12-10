package locacaomidias.controladores;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import locacaomidias.dao.TipoDAO;
import locacaomidias.entidades.Tipo;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
@WebServlet( name = "TiposServlet", 
             urlPatterns = { "/processaTipos" } )
public class TiposServlet extends HttpServlet {

    protected void processRequest( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        
        String acao = request.getParameter( "acao" );
        RequestDispatcher disp = null;

        try ( TipoDAO dao = new TipoDAO() ){

            if ( acao.equals( "inserir" ) ) {

                String descricao = request.getParameter( "descricao" );

                Tipo g = new Tipo();
                g.setDescricao( descricao );

                Utils.validar( g, "id" );
                dao.salvar( g );
                disp = request.getRequestDispatcher(
                        "/tipos/listagem.jsp" );

            } else if ( acao.equals( "alterar" ) ) {

                int id = Utils.getInteger( request, "id" );
                String descricao = request.getParameter( "descricao" );

                Tipo g = dao.obterPorId( id );
                g.setDescricao( descricao );
                

                Utils.validar( g );
                dao.atualizar( g );
                disp = request.getRequestDispatcher(
                        "/tipos/listagem.jsp" );

            } else if ( acao.equals( "excluir" ) ) {

                int id = Utils.getInteger( request, "id" );
                Tipo g = dao.obterPorId( id );

                dao.excluir( g );
                disp = request.getRequestDispatcher(
                        "/tipos/listagem.jsp" );

            } else {
                
                int id = Utils.getInteger( request, "id" );
                Tipo g = dao.obterPorId(id);
                request.setAttribute( "tipo", g );
                
                if ( acao.equals( "prepararAlteracao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/tipos/alterar.jsp" );
                } else if ( acao.equals( "prepararExclusao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/tipos/excluir.jsp" );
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
        return "TiposServlet";
    }

}
