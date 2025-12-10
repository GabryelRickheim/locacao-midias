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
import locacaomidias.entidades.ItemLocacao;
import locacaomidias.entidades.Midia;
import locacaomidias.entidades.Tipo;

/**
 *
 * @author Gabryel
 */
public class ItemLocacaoDAO extends DAO<ItemLocacao> {
    
    public ItemLocacaoDAO() throws SQLException {
    }
    
    @Override
    public void salvar( ItemLocacao obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "INSERT INTO " + 
                "item_locacao( locacao_id, exemplar_codigo_interno, valor ) " + 
                "VALUES( ?, ?, ? );");

        stmt.setInt( 1, obj.getLocacao().getId() );
        stmt.setInt( 2, obj.getExemplar().getCodigo_interno() );
        stmt.setBigDecimal( 3, obj.getValor() );

        stmt.executeUpdate();
        stmt.close();

    }

    @Override
    public void atualizar( ItemLocacao obj ) throws SQLException {

    }
    
    @Override
    public void excluir( ItemLocacao obj ) throws SQLException {

    }

    @Override
    public List<ItemLocacao> listarTodos() throws SQLException {

        return null;

    }

    @Override
    public ItemLocacao obterPorId( int id ) throws SQLException {

        return null;

    }

    public List<ItemLocacao> obterPorIdLocacao( int idLocacao ) throws SQLException {

        List<ItemLocacao> itensLocacao = new ArrayList<>();

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM item_locacao il " +
                "INNER JOIN exemplar ON il.exemplar_codigo_interno = exemplar.codigo_interno " +
                "INNER JOIN midia ON midia.id = exemplar.midia_id " +
                "INNER JOIN ator_atriz atorPrincipal ON midia.ator_atriz_principal = atorPrincipal.id " +
                "INNER JOIN ator_atriz atorCoadjuvante ON midia.ator_atriz_coadjuvante = atorCoadjuvante.id " +
                "INNER JOIN genero ON midia.genero_id = genero.id " +
                "INNER JOIN classificacao_etaria ON midia.classificacao_etaria_id = classificacao_etaria.id " +
                "INNER JOIN tipo ON midia.tipo_id = tipo.id " +
                "INNER JOIN classificacao_interna ON midia.classificacao_interna_id = classificacao_interna.id " +
                "WHERE il.locacao_id = ?;" );

        stmt.setLong( 1, idLocacao );

        ResultSet rs = stmt.executeQuery();

        while ( rs.next() ) {

            ItemLocacao il = new ItemLocacao();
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
            
            il.setExemplar(e);
            il.setValor(rs.getBigDecimal("il.valor"));
            
            itensLocacao.add( il );

        }

        rs.close();
        stmt.close();

        System.out.println(itensLocacao);

        return itensLocacao;

    }
    
}

