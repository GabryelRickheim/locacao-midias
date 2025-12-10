package locacaomidias.controladores;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import locacaomidias.dao.ClassificacaoEtariaDAO;
import locacaomidias.entidades.ClassificacaoEtaria;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
@WebServlet( name = "ClassificacoesEtariasServlet", 
             urlPatterns = { "/processaClassificacoesEtarias" } )
public class ClassificacoesEtariasServlet extends HttpServlet {

    protected void processRequest( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        
        String acao = request.getParameter( "acao" );
        RequestDispatcher disp = null;

        try ( ClassificacaoEtariaDAO dao = new ClassificacaoEtariaDAO() ){

            if ( acao.equals( "inserir" ) ) {

                String descricao = request.getParameter( "descricao" );

                ClassificacaoEtaria ce = new ClassificacaoEtaria();
                ce.setDescricao( descricao );

                Utils.validar( ce, "id" );
                dao.salvar( ce );
                disp = request.getRequestDispatcher(
                        "/classificacoesEtarias/listagem.jsp" );

            } else if ( acao.equals( "alterar" ) ) {

                int id = Utils.getInteger( request, "id" );
                String descricao = request.getParameter( "descricao" );

                ClassificacaoEtaria ce = dao.obterPorId( id );
                ce.setDescricao( descricao );
                

                Utils.validar( ce );
                dao.atualizar( ce );
                disp = request.getRequestDispatcher(
                        "/classificacoesEtarias/listagem.jsp" );

            } else if ( acao.equals( "excluir" ) ) {

                int id = Utils.getInteger( request, "id" );
                ClassificacaoEtaria ce = dao.obterPorId( id );

                dao.excluir( ce );
                disp = request.getRequestDispatcher(
                        "/classificacoesEtarias/listagem.jsp" );

            } else {
                
                int id = Utils.getInteger( request, "id" );
                ClassificacaoEtaria ce = dao.obterPorId(id);
                request.setAttribute( "classificacaoEtaria", ce );
                
                if ( acao.equals( "prepararAlteracao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/classificacoesEtarias/alterar.jsp" );
                } else if ( acao.equals( "prepararExclusao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/classificacoesEtarias/excluir.jsp" );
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
        return "ClassificacoesEtariasServlet";
    }

}
