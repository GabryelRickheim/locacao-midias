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
import locacaomidias.entidades.Genero;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
public class GeneroDAO extends DAO<Genero> {
    
    public GeneroDAO() throws SQLException {
    }
    
    @Override
    public void salvar( Genero obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "INSERT INTO " + 
                "genero( descricao ) " + 
                "VALUES( ? );",
                new String[]{ "insert_id" } );

        stmt.setString( 1, obj.getDescricao() );

        stmt.executeUpdate();
        obj.setId( Utils.getChavePrimariaAposInsercao( stmt, "insert_id" ) );
        stmt.close();

    }

    @Override
    public void atualizar( Genero obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "UPDATE genero " + 
                "SET" + 
                "    descricao = ? " + 
                "WHERE" + 
                "    id = ?;" );

        stmt.setString( 1, obj.getDescricao() );
        stmt.setInt(2, obj.getId());
        stmt.executeUpdate();
        stmt.close();

    }
    
    @Override
    public void excluir( Genero obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "DELETE FROM genero WHERE id = ?;" );

        stmt.setInt( 1, obj.getId() );

        stmt.executeUpdate();
        stmt.close();

    }

    @Override
    public List<Genero> listarTodos() throws SQLException {

        List<Genero> lista = new ArrayList<>();

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM genero " + 
                "ORDER BY descricao;" );

        ResultSet rs = stmt.executeQuery();

        while ( rs.next() ) {

            Genero g = new Genero();

            g.setId(rs.getInt("id"));
            g.setDescricao(rs.getString("descricao"));

            lista.add( g );

        }

        rs.close();
        stmt.close();

        return lista;

    }

    @Override
    public Genero obterPorId( int id ) throws SQLException {

        Genero g = null;

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM genero " +
                "WHERE id = ?;" );

        stmt.setInt( 1, id );

        ResultSet rs = stmt.executeQuery();

        if ( rs.next() ) {

            g = new Genero();

            g.setId(rs.getInt("id"));
            g.setDescricao(rs.getString("descricao"));


        }

        rs.close();
        stmt.close();

        return g;

    }
    
}

