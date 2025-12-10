package locacaomidias.controladores;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import locacaomidias.dao.ExemplarDAO;
import locacaomidias.dao.MidiaDAO;
import locacaomidias.entidades.Exemplar;
import locacaomidias.entidades.Midia;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
@WebServlet( name = "ExemplaresServlet", 
             urlPatterns = { "/processaExemplares" } )
public class ExemplaresServlet extends HttpServlet {

    protected void processRequest( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        
        String acao = request.getParameter( "acao" );
        RequestDispatcher disp = null;

        try ( ExemplarDAO dao = new ExemplarDAO();
              MidiaDAO daoMidia = new MidiaDAO(); ){

            if ( acao.equals( "inserir" ) ) {

                boolean disponivel = true;
                int midia = Utils.getInteger( request, "midia" );

                Midia m = daoMidia.obterPorId( midia );

                Exemplar e = new Exemplar();
                e.setDisponivel( disponivel );
                e.setMidia( m );

                Utils.validar( e, "id" );
                dao.salvar( e );
                disp = request.getRequestDispatcher(
                        "/exemplares/listagem.jsp" );

            } else if ( acao.equals( "alterar" ) ) {

                int id = Utils.getInteger( request, "id" );
                boolean disponivel = request.getParameter( "disponivel" ) != null;
                int midia = Utils.getInteger( request, "midia" );

                Midia m = daoMidia.obterPorId( midia );

                Exemplar e = dao.obterPorId( id );
                e.setDisponivel( disponivel );
                e.setMidia( m );

                Utils.validar( e );
                dao.atualizar( e );
                disp = request.getRequestDispatcher(
                        "/exemplares/listagem.jsp" );

            } else if ( acao.equals( "excluir" ) ) {

                int id = Utils.getInteger( request, "id" );
                Exemplar e = dao.obterPorId( id );

                dao.excluir( e );
                disp = request.getRequestDispatcher(
                        "/exemplares/listagem.jsp" );

            } else {
                
                int id = Utils.getInteger( request, "id" );
                Exemplar e = dao.obterPorId( id );
                request.setAttribute( "exemplar", e );
                
                if ( acao.equals( "prepararAlteracao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/exemplares/alterar.jsp" );
                } else if ( acao.equals( "prepararExclusao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/exemplares/excluir.jsp" );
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
        return "ExemplaresServlet";
    }

}
