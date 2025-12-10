/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package locacaomidias.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import locacaomidias.entidades.Ator;
import locacaomidias.entidades.ClassificacaoEtaria;
import locacaomidias.entidades.ClassificacaoInterna;
import locacaomidias.entidades.Genero;
import locacaomidias.entidades.Midia;
import locacaomidias.entidades.Tipo;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
public class MidiaDAO extends DAO<Midia> {
    
    public MidiaDAO() throws SQLException {
    }
    
    @Override
    public void salvar( Midia obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "INSERT INTO " + 
                "midia( `titulo`, " +
                "    `anoLancamento`, " +
                "    `codigoBarras`, " +
                "    `duracaoEmMinutos`, " +
                "    `ator_atriz_principal`, " +
                "    `ator_atriz_coadjuvante`, " +
                "    `genero_id`, " +
                "    `classificacao_etaria_id`, " +
                "    `tipo_id`, " +
                "    `classificacao_interna_id`) " +
                "VALUES( ?, ?, ?, ?, ?, ?, ?, ?, ?, ? );",
                new String[]{ "insert_id" } );

        stmt.setString( 1, obj.getTitulo() );
        stmt.setString( 2, obj.getAnoLancamento() );
        stmt.setString( 3, obj.getCodigoBarras() );
        stmt.setInt( 4, obj.getDuracaoEmMinutos() );
        stmt.setInt( 5, obj.getAtorPrincipal().getId() );
        stmt.setInt( 6, obj.getAtorCoadjuvante().getId() );
        stmt.setInt( 7, obj.getGenero().getId() );
        stmt.setInt( 8, obj.getClassificacao_etaria().getId() );
        stmt.setInt( 9, obj.getTipo().getId() );
        stmt.setInt( 10, obj.getClassificacao_interna().getId() );
        

        stmt.executeUpdate();
        obj.setId( Utils.getChavePrimariaAposInsercao( stmt, "insert_id" ) );
        stmt.close();

    }

    @Override
    public void atualizar( Midia obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "UPDATE midia " + 
                "SET" + 
                "    titulo = ?," +
                "    anoLancamento = ?," +
                "    codigoBarras = ?," +
                "    duracaoEmMinutos = ?," +
                "    ator_atriz_principal = ?," +
                "    ator_atriz_coadjuvante = ?," +
                "    genero_id = ?," +
                "    classificacao_etaria_id = ?," +
                "    tipo_id = ?," +
                "    classificacao_interna_id = ? " +
                "WHERE" + 
                "    id = ?;" );

        stmt.setString( 1, obj.getTitulo() );
        stmt.setString( 2, obj.getAnoLancamento() );
        stmt.setString( 3, obj.getCodigoBarras() );
        stmt.setInt( 4, obj.getDuracaoEmMinutos() );
        stmt.setInt( 5, obj.getAtorPrincipal().getId() );
        stmt.setInt( 6, obj.getAtorCoadjuvante().getId() );
        stmt.setInt( 7, obj.getGenero().getId() );
        stmt.setInt( 8, obj.getClassificacao_etaria().getId() );
        stmt.setInt( 9, obj.getTipo().getId() );
        stmt.setInt( 10, obj.getClassificacao_interna().getId() );
        stmt.setInt(11, obj.getId());
        
        stmt.executeUpdate();
        stmt.close();

    }
    
    @Override
    public void excluir( Midia obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "DELETE FROM midia " + 
                "WHERE id = ?;" );

        stmt.setInt( 1, obj.getId() );

        stmt.executeUpdate();
        stmt.close();

    }

    @Override
    public List<Midia> listarTodos() throws SQLException {

        List<Midia> lista = new ArrayList<>();

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM midia " +
                "INNER JOIN ator_atriz atorPrincipal ON midia.ator_atriz_principal = atorPrincipal.id " +
                "INNER JOIN ator_atriz atorCoadjuvante ON midia.ator_atriz_coadjuvante = atorCoadjuvante.id " +
                "INNER JOIN genero ON midia.genero_id = genero.id " +
                "INNER JOIN classificacao_etaria ON midia.classificacao_etaria_id = classificacao_etaria.id " +
                "INNER JOIN tipo ON midia.tipo_id = tipo.id " +
                "INNER JOIN classificacao_interna ON midia.classificacao_interna_id = classificacao_interna.id " +
                "ORDER BY titulo, anoLancamento;"
            );

        ResultSet rs = stmt.executeQuery();

        while ( rs.next() ) {

            Midia m = new Midia();
            Ator ap = new Ator();
            Ator ac = new Ator();
            Genero g = new Genero();
            ClassificacaoEtaria ce = new ClassificacaoEtaria();
            Tipo t = new Tipo();
            ClassificacaoInterna ci = new ClassificacaoInterna();

            ap.setId(rs.getInt("atorPrincipal.id"));
            ap.setNome(rs.getString("atorPrincipal.nome"));
            ap.setSobrenome(rs.getString("atorPrincipal.sobrenome"));
            ap.setDataEstreia(rs.getDate("atorPrincipal.dataEstreia"));

            ac.setId(rs.getInt("atorCoadjuvante.id"));
            ac.setNome(rs.getString("atorCoadjuvante.nome"));
            ac.setSobrenome(rs.getString("atorCoadjuvante.sobrenome"));
            ac.setDataEstreia(rs.getDate("atorCoadjuvante.dataEstreia"));

            g.setId(rs.getInt("genero.id"));
            g.setDescricao(rs.getString("genero.descricao"));

            ce.setId(rs.getInt("classificacao_etaria.id"));
            ce.setDescricao(rs.getString("classificacao_etaria.descricao"));

            t.setId(rs.getInt("tipo.id"));
            t.setDescricao(rs.getString("tipo.descricao"));

            ci.setId(rs.getInt("classificacao_interna.id"));
            ci.setDescricao(rs.getString("classificacao_interna.descricao"));
            ci.setValorAluguel(rs.getBigDecimal("classificacao_interna.valorAluguel"));

            m.setId(rs.getInt("midia.id"));
            m.setTitulo(rs.getString("midia.titulo"));
            m.setAnoLancamento(rs.getString("midia.anoLancamento"));
            m.setCodigoBarras(rs.getString("midia.codigoBarras"));
            m.setDuracaoEmMinutos(rs.getInt("midia.duracaoEmMinutos"));
            m.setAtorPrincipal(ap);
            m.setAtorCoadjuvante(ac);
            m.setGenero(g);
            m.setClassificacao_etaria(ce);
            m.setTipo(t);
            m.setClassificacao_interna(ci);

            lista.add( m );

        }

        rs.close();
        stmt.close();

        return lista;

    }

    @Override
    public Midia obterPorId( int id ) throws SQLException {

        Midia m = null;

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM midia " +
                "INNER JOIN ator_atriz atorPrincipal ON midia.ator_atriz_principal = atorPrincipal.id " +
                "INNER JOIN ator_atriz atorCoadjuvante ON midia.ator_atriz_coadjuvante = atorCoadjuvante.id " +
                "INNER JOIN genero ON midia.genero_id = genero.id " +
                "INNER JOIN classificacao_etaria ON midia.classificacao_etaria_id = classificacao_etaria.id " +
                "INNER JOIN tipo ON midia.tipo_id = tipo.id " +
                "INNER JOIN classificacao_interna ON midia.classificacao_interna_id = classificacao_interna.id " +
                "WHERE midia.id = ?;" );

        stmt.setInt( 1, id );

        ResultSet rs = stmt.executeQuery();

        if ( rs.next() ) {

            m = new Midia();
            Ator ap = new Ator();
            Ator ac = new Ator();
            Genero g = new Genero();
            ClassificacaoEtaria ce = new ClassificacaoEtaria();
            Tipo t = new Tipo();
            ClassificacaoInterna ci = new ClassificacaoInterna();

            ap.setId(rs.getInt("atorPrincipal.id"));
            ap.setNome(rs.getString("atorPrincipal.nome"));
            ap.setSobrenome(rs.getString("atorPrincipal.sobrenome"));
            ap.setDataEstreia(rs.getDate("atorPrincipal.dataEstreia"));

            ac.setId(rs.getInt("atorCoadjuvante.id"));
            ac.setNome(rs.getString("atorCoadjuvante.nome"));
            ac.setSobrenome(rs.getString("atorCoadjuvante.sobrenome"));
            ac.setDataEstreia(rs.getDate("atorCoadjuvante.dataEstreia"));

            g.setId(rs.getInt("genero.id"));
            g.setDescricao(rs.getString("genero.descricao"));

            ce.setId(rs.getInt("classificacao_etaria.id"));
            ce.setDescricao(rs.getString("classificacao_etaria.descricao"));

            t.setId(rs.getInt("tipo.id"));
            t.setDescricao(rs.getString("tipo.descricao"));

            ci.setId(rs.getInt("classificacao_interna.id"));
            ci.setDescricao(rs.getString("classificacao_interna.descricao"));
            ci.setValorAluguel(rs.getBigDecimal("classificacao_interna.valorAluguel"));

            m.setId(rs.getInt("midia.id"));
            m.setTitulo(rs.getString("midia.titulo"));
            m.setAnoLancamento(rs.getString("midia.anoLancamento"));
            m.setCodigoBarras(rs.getString("midia.codigoBarras"));
            m.setDuracaoEmMinutos(rs.getInt("midia.duracaoEmMinutos"));
            m.setAtorPrincipal(ap);
            m.setAtorCoadjuvante(ac);
            m.setGenero(g);
            m.setClassificacao_etaria(ce);
            m.setTipo(t);
            m.setClassificacao_interna(ci);

        }

        rs.close();
        stmt.close();

        return m;

    }
    
}

