package locacaomidias.controladores;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import locacaomidias.dao.MidiaDAO;
import locacaomidias.dao.AtorDAO;
import locacaomidias.dao.GeneroDAO;
import locacaomidias.dao.ClassificacaoEtariaDAO;
import locacaomidias.dao.TipoDAO;
import locacaomidias.dao.ClassificacaoInternaDAO;
import locacaomidias.entidades.Midia;
import locacaomidias.entidades.Ator;
import locacaomidias.entidades.Genero;
import locacaomidias.entidades.ClassificacaoEtaria;
import locacaomidias.entidades.Tipo;
import locacaomidias.entidades.ClassificacaoInterna;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
@WebServlet( name = "MidiasServlet", 
             urlPatterns = { "/processaMidias" } )
public class MidiasServlet extends HttpServlet {

    protected void processRequest( 
            HttpServletRequest request, 
            HttpServletResponse response )
            throws ServletException, IOException {
        
        String acao = request.getParameter( "acao" );
        RequestDispatcher disp = null;
        
        try ( AtorDAO daoAtor = new AtorDAO();
              GeneroDAO daoGenero = new GeneroDAO();
              MidiaDAO dao = new MidiaDAO();
              ClassificacaoEtariaDAO daoClassificacaoEtaria = new ClassificacaoEtariaDAO();
              TipoDAO daoTipo = new TipoDAO();
              ClassificacaoInternaDAO daoClassificacaoInterna = new ClassificacaoInternaDAO(); ) {

            if ( acao.equals( "inserir" ) ) {

                String titulo = request.getParameter( "titulo" );
                String anoLancamento = request.getParameter( "anoLancamento" );
                String codigoBarras = request.getParameter( "codigoBarras" );
                int duracaoEmMinutos = Utils.getInteger( request, "duracaoEmMinutos" );
                int atorPrincipal = Utils.getInteger( request, "atorPrincipal" );
                int atorCoadjuvante = Utils.getInteger( request, "atorCoadjuvante" );
                int genero = Utils.getInteger( request, "genero" );
                int classificacaoEtaria = Utils.getInteger( request, "classificacaoEtaria" );
                int tipo = Utils.getInteger( request, "tipo" );
                int classificacaoInterna = Utils.getInteger( request, "classificacaoInterna" );

                Ator atorP = daoAtor.obterPorId( atorPrincipal );
                Ator atorC = daoAtor.obterPorId( atorCoadjuvante );
                Genero g = daoGenero.obterPorId( genero );
                ClassificacaoEtaria ce = daoClassificacaoEtaria.obterPorId( classificacaoEtaria );
                Tipo t = daoTipo.obterPorId( tipo );
                ClassificacaoInterna ci = daoClassificacaoInterna.obterPorId( classificacaoInterna );

                Midia m = new Midia();
                m.setTitulo( titulo );
                m.setAnoLancamento( anoLancamento );
                m.setCodigoBarras( codigoBarras );
                m.setDuracaoEmMinutos( duracaoEmMinutos );
                m.setAtorPrincipal( atorP );
                m.setAtorCoadjuvante( atorC );
                m.setGenero( g );
                m.setClassificacao_etaria( ce );
                m.setTipo( t );
                m.setClassificacao_interna( ci );

                Utils.validar( m, "id" );
                dao.salvar( m );
                disp = request.getRequestDispatcher(
                        "/midias/listagem.jsp" );

            } else if ( acao.equals( "alterar" ) ) {

                int id = Utils.getInteger( request, "id" );
                String titulo = request.getParameter( "titulo" );
                String anoLancamento = request.getParameter( "anoLancamento" );
                String codigoBarras = request.getParameter( "codigoBarras" );
                int duracaoEmMinutos = Utils.getInteger( request, "duracaoEmMinutos" );
                int atorPrincipal = Utils.getInteger( request, "atorPrincipal" );
                int atorCoadjuvante = Utils.getInteger( request, "atorCoadjuvante" );
                int genero = Utils.getInteger( request, "genero" );
                int classificacaoEtaria = Utils.getInteger( request, "classificacaoEtaria" );
                int tipo = Utils.getInteger( request, "tipo" );
                int classificacaoInterna = Utils.getInteger( request, "classificacaoInterna" );

                Ator atorP = daoAtor.obterPorId( atorPrincipal );
                Ator atorC = daoAtor.obterPorId( atorCoadjuvante );
                Genero g = daoGenero.obterPorId( genero );
                ClassificacaoEtaria ce = daoClassificacaoEtaria.obterPorId( classificacaoEtaria );
                Tipo t = daoTipo.obterPorId( tipo );
                ClassificacaoInterna ci = daoClassificacaoInterna.obterPorId( classificacaoInterna );

                Midia m = dao.obterPorId( id );
                m.setTitulo( titulo );
                m.setAnoLancamento( anoLancamento );
                m.setCodigoBarras( codigoBarras );
                m.setDuracaoEmMinutos( duracaoEmMinutos );
                m.setAtorPrincipal( atorP );
                m.setAtorCoadjuvante( atorC );
                m.setGenero( g );
                m.setClassificacao_etaria( ce );
                m.setTipo( t );
                m.setClassificacao_interna( ci );

                Utils.validar( m );
                dao.atualizar( m );
                disp = request.getRequestDispatcher(
                        "/midias/listagem.jsp" );

            } else if ( acao.equals( "excluir" ) ) {

                int id = Utils.getInteger( request, "id" );
                Midia m = dao.obterPorId( id );

                dao.excluir( m );
                disp = request.getRequestDispatcher(
                        "/midias/listagem.jsp" );

            } else {
                
                int id = Utils.getInteger( request, "id" );
                Midia m = dao.obterPorId( id );
                request.setAttribute( "midia", m );
                
                if ( acao.equals( "prepararAlteracao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/midias/alterar.jsp" );
                } else if ( acao.equals( "prepararExclusao" ) ) {
                    disp = request.getRequestDispatcher( 
                            "/midias/excluir.jsp" );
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
        return "MidiasServlet";
    }

}
