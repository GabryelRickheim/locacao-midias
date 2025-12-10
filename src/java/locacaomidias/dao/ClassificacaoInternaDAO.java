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
import locacaomidias.entidades.ClassificacaoInterna;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
public class ClassificacaoInternaDAO extends DAO<ClassificacaoInterna> {
    
    public ClassificacaoInternaDAO() throws SQLException {
    }
    
    @Override
    public void salvar( ClassificacaoInterna obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "INSERT INTO " + 
                "classificacao_interna( descricao, valorAluguel ) " + 
                "VALUES( ?, ? );",
                new String[]{ "insert_id" } );

        stmt.setString( 1, obj.getDescricao() );
        stmt.setBigDecimal( 2, obj.getValorAluguel() );

        stmt.executeUpdate();
        obj.setId( Utils.getChavePrimariaAposInsercao( stmt, "insert_id" ) );
        stmt.close();

    }

    @Override
    public void atualizar( ClassificacaoInterna obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "UPDATE classificacao_interna " + 
                "SET" + 
                "    descricao = ?," + 
                "    valorAluguel = ? " +
                "WHERE" + 
                "    id = ?;" );

        stmt.setString( 1, obj.getDescricao() );
        stmt.setBigDecimal( 2, obj.getValorAluguel() );
        stmt.setInt( 3, obj.getId() );
        stmt.executeUpdate();
        stmt.close();

    }
    
    @Override
    public void excluir( ClassificacaoInterna obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "DELETE FROM classificacao_interna " + 
                "WHERE id = ?;" );

        stmt.setInt( 1, obj.getId() );

        stmt.executeUpdate();
        stmt.close();

    }

    @Override
    public List<ClassificacaoInterna> listarTodos() throws SQLException {

        List<ClassificacaoInterna> lista = new ArrayList<>();

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM classificacao_interna " + 
                "ORDER BY descricao, valorAluguel;" );

        ResultSet rs = stmt.executeQuery();

        while ( rs.next() ) {

            ClassificacaoInterna ci = new ClassificacaoInterna();

            ci.setId(rs.getInt("id"));
            ci.setDescricao(rs.getString("descricao"));
            ci.setValorAluguel(rs.getBigDecimal("valorAluguel"));

            lista.add( ci );

        }

        rs.close();
        stmt.close();

        return lista;

    }

    @Override
    public ClassificacaoInterna obterPorId( int id ) throws SQLException {

        ClassificacaoInterna ci = null;

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM classificacao_interna " +
                "WHERE id = ?;" );

        stmt.setInt( 1, id );

        ResultSet rs = stmt.executeQuery();

        if ( rs.next() ) {

            ci = new ClassificacaoInterna();

            ci.setId(rs.getInt("id"));
            ci.setDescricao(rs.getString("descricao"));
            ci.setValorAluguel(rs.getBigDecimal("valorAluguel"));

        }

        rs.close();
        stmt.close();

        return ci;

    }
    
}

