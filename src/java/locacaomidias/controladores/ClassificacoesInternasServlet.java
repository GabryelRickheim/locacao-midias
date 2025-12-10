package locacaomidias.controladores;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import locacaomidias.dao.ClassificacaoInternaDAO;
import locacaomidias.entidades.ClassificacaoInterna;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
@WebServlet( name = "ClassificacoesInternasServlet", 
             urlPatterns = { "/processaClassificacoesInternas" } )
public class ClassificacoesInternasServlet extends HttpServlet {

    protected void processRequest( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        
        String acao = request.getParameter( "acao" );
        RequestDispatcher disp = null;

        try ( ClassificacaoInternaDAO dao = new ClassificacaoInternaDAO() ){

            if ( acao.equals( "inserir" ) ) {

                String descricao = request.getParameter( "descricao" );
                BigDecimal valorAluguel = Utils.getBigDecimal( request, "valorAluguel" );

                ClassificacaoInterna ce = new ClassificacaoInterna();
                ce.setDescricao( descricao );
                ce.setValorAluguel( valorAluguel );

                Utils.validar( ce, "id" );
                dao.salvar( ce );
                disp = request.getRequestDispatcher(
                        "/classificacoesInternas/listagem.jsp" );

            } else if ( acao.equals( "alterar" ) ) {

                int id = Utils.getInteger( request, "id" );
                String descricao = request.getParameter( "descricao" );
                BigDecimal valorAluguel = Utils.getBigDecimal( request, "valorAluguel" );

                ClassificacaoInterna ce = dao.obterPorId( id );
                ce.setDescricao( descricao );
                ce.setValorAluguel( valorAluguel );
                
                Utils.validar( ce );
                dao.atualizar( ce );
                disp = request.getRequestDispatcher(
                        "/classificacoesInternas/listagem.jsp" );

            } else if ( acao.equals( "excluir" ) ) {

                int id = Utils.getInteger( request, "id" );
                ClassificacaoInterna ce = dao.obterPorId( id );

                dao.excluir( ce );
                disp = request.getRequestDispatcher(
                        "/classificacoesInternas/listagem.jsp" );

            } else {
                
                int id = Utils.getInteger( request, "id" );
                ClassificacaoInterna ce = dao.obterPorId(id);
                request.setAttribute( "classificacaoInterna", ce );
                
                if ( acao.equals( "prepararAlteracao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/classificacoesInternas/alterar.jsp" );
                } else if ( acao.equals( "prepararExclusao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/classificacoesInternas/excluir.jsp" );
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
        return "ClassificacoesInternasServlet";
    }

}
