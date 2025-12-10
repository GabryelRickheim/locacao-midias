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
import locacaomidias.entidades.Exemplar;
import locacaomidias.entidades.Genero;
import locacaomidias.entidades.Midia;
import locacaomidias.entidades.Tipo;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
public class ExemplarDAO extends DAO<Exemplar> {
    
    public ExemplarDAO() throws SQLException {
    }
    
    @Override
    public void salvar( Exemplar obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "INSERT INTO " + 
                "exemplar( disponivel, midia_id ) " + 
                "VALUES( ?, ? );",
                new String[]{ "insert_id" } );

        stmt.setBoolean( 1, obj.isDisponivel() );
        stmt.setInt( 2, obj.getMidia().getId() );

        stmt.executeUpdate();
        obj.setCodigo_interno( Utils.getChavePrimariaAposInsercao( stmt, "insert_id" ) );
        stmt.close();

    }

    @Override
    public void atualizar( Exemplar obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "UPDATE exemplar " + 
                "SET" + 
                "    disponivel = ?," + 
                "    midia_id = ? " +
                "WHERE" + 
                "    codigo_interno = ?;" );

        stmt.setBoolean( 1, obj.isDisponivel() );
        stmt.setInt( 2, obj.getMidia().getId() );
        stmt.setInt( 3, obj.getCodigo_interno() );
        stmt.executeUpdate();
        stmt.close();

    }
    
    @Override
    public void excluir( Exemplar obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "DELETE FROM exemplar " + 
                "WHERE codigo_interno = ?;" );

        stmt.setInt( 1, obj.getCodigo_interno() );

        stmt.executeUpdate();
        stmt.close();

    }

    @Override
    public List<Exemplar> listarTodos() throws SQLException {

        List<Exemplar> lista = new ArrayList<>();

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM exemplar " + 
                "INNER JOIN midia ON midia.id = exemplar.midia_id " +
                "INNER JOIN ator_atriz atorPrincipal ON midia.ator_atriz_principal = atorPrincipal.id " +
                "INNER JOIN ator_atriz atorCoadjuvante ON midia.ator_atriz_coadjuvante = atorCoadjuvante.id " +
                "INNER JOIN genero ON midia.genero_id = genero.id " +
                "INNER JOIN classificacao_etaria ON midia.classificacao_etaria_id = classificacao_etaria.id " +
                "INNER JOIN tipo ON midia.tipo_id = tipo.id " +
                "INNER JOIN classificacao_interna ON midia.classificacao_interna_id = classificacao_interna.id " +
                "ORDER BY titulo, anoLancamento, disponivel DESC;" );

        ResultSet rs = stmt.executeQuery();

        while ( rs.next() ) {

            Exemplar e = new Exemplar();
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

            e.setCodigo_interno(rs.getInt("exemplar.codigo_interno"));
            e.setDisponivel(rs.getBoolean("exemplar.disponivel"));
            e.setMidia(m);

            lista.add( e );

        }

        rs.close();
        stmt.close();

        return lista;

    }

    @Override
    public Exemplar obterPorId( int id ) throws SQLException {

        Exemplar e = null;

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM exemplar " + 
                "INNER JOIN midia ON midia.id = exemplar.midia_id " +
                "INNER JOIN ator_atriz atorPrincipal ON midia.ator_atriz_principal = atorPrincipal.id " +
                "INNER JOIN ator_atriz atorCoadjuvante ON midia.ator_atriz_coadjuvante = atorCoadjuvante.id " +
                "INNER JOIN genero ON midia.genero_id = genero.id " +
                "INNER JOIN classificacao_etaria ON midia.classificacao_etaria_id = classificacao_etaria.id " +
                "INNER JOIN tipo ON midia.tipo_id = tipo.id " +
                "INNER JOIN classificacao_interna ON midia.classificacao_interna_id = classificacao_interna.id " +
                "WHERE exemplar.codigo_interno = ?;" );

        stmt.setInt( 1, id );

        ResultSet rs = stmt.executeQuery();

        if ( rs.next() ) {

            e = new Exemplar();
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

            e.setCodigo_interno(rs.getInt("exemplar.codigo_interno"));
            e.setDisponivel(rs.getBoolean("exemplar.disponivel"));
            e.setMidia(m);

        }

        rs.close();
        stmt.close();

        return e;

    }
    
}

