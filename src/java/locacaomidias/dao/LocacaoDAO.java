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

import locacaomidias.entidades.Cidade;
import locacaomidias.entidades.Cliente;
import locacaomidias.entidades.Estado;
import locacaomidias.entidades.Locacao;
import locacaomidias.utils.Utils;

/**
 *
 * @author Gabryel
 */
public class LocacaoDAO extends DAO<Locacao> {
    
    public LocacaoDAO() throws SQLException {
    }
    
    @Override
    public void salvar( Locacao obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "INSERT INTO " + 
                "locacao( dataInicio, dataFim, cancelada, cliente_id ) " + 
                "VALUES( ?, ?, ?, ? );",
                new String[]{ "insert_id" } );

        stmt.setDate( 1, obj.getDataInicio() );
        stmt.setDate( 2, obj.getDataFim() );
        stmt.setBoolean( 3, obj.isCancelada() );
        stmt.setInt( 4, obj.getCliente().getId() );

        stmt.executeUpdate();
        obj.setId( Utils.getChavePrimariaAposInsercao( stmt, "insert_id" ) );
        stmt.close();

    }

    @Override
    public void atualizar( Locacao obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "UPDATE locacao " + 
                "SET" + 
                "    dataInicio = ?," +
                "    dataFim = ?," +
                "    cancelada = ?," +
                "    cliente_id = ? " + 
                "WHERE" + 
                "    id = ?;" );

        stmt.setDate( 1, obj.getDataInicio() );
        stmt.setDate( 2, obj.getDataFim() );
        stmt.setBoolean( 3, obj.isCancelada() );
        stmt.setInt( 4, obj.getCliente().getId() );
        stmt.setInt( 5, obj.getId() );
        stmt.executeUpdate();
        stmt.close();

    }
    
    @Override
    public void excluir( Locacao obj ) throws SQLException {

        PreparedStatement stmt = getConnection().prepareStatement(
                "DELETE FROM locacao " + 
                "WHERE id = ?;" );

        stmt.setInt( 1, obj.getId() );

        stmt.executeUpdate();
        stmt.close();

    }

    @Override
    public List<Locacao> listarTodos() throws SQLException {

        List<Locacao> lista = new ArrayList<>();

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM locacao " +
                "INNER JOIN cliente ON cliente.id = locacao.cliente_id " +
                "INNER JOIN cidade ON cidade.id = cliente.cidade_id " +
                "INNER JOIN estado ON estado.id = cidade.estado_id " +
                "ORDER BY locacao.id;" );

        ResultSet rs = stmt.executeQuery();

        while ( rs.next() ) {

            Locacao l = new Locacao();
            Cliente c = new Cliente();
            Cidade cid = new Cidade();
            Estado e = new Estado();

            e.setId(rs.getInt("estado.id"));
            e.setNome(rs.getString("estado.nome"));
            e.setSigla(rs.getString("estado.sigla"));

            cid.setId(rs.getInt("cidade.id"));
            cid.setNome(rs.getString("cidade.nome"));
            cid.setEstado(e);

            c.setId(rs.getInt("cliente.id"));
            c.setNome(rs.getString("cliente.nome"));
            c.setSobrenome(rs.getString("cliente.sobrenome"));
            c.setDataNascimento(rs.getDate("cliente.dataNascimento"));
            c.setCpf(rs.getString("cliente.cpf"));
            c.setEmail(rs.getString("cliente.email"));
            c.setLogradouro(rs.getString("cliente.logradouro"));
            c.setNumero(rs.getString("cliente.numero"));
            c.setBairro(rs.getString("cliente.bairro"));
            c.setCep(rs.getString("cliente.cep"));
            c.setCidade(cid);

            l.setId(rs.getInt("locacao.id"));
            l.setDataInicio(rs.getDate("locacao.dataInicio"));
            l.setDataFim(rs.getDate("locacao.dataFim"));
            l.setCancelada(rs.getBoolean("locacao.cancelada"));
            l.setCliente(c);

            lista.add( l );

        }

        rs.close();
        stmt.close();

        return lista;

    }

    @Override
    public Locacao obterPorId( int id ) throws SQLException {

        Locacao l = null;

        PreparedStatement stmt = getConnection().prepareStatement(
                "SELECT * FROM locacao " +
                "INNER JOIN cliente ON cliente.id = locacao.cliente_id " +
                "INNER JOIN cidade ON cidade.id = cliente.cidade_id " +
                "INNER JOIN estado ON estado.id = cidade.estado_id " +
                "WHERE locacao.id = ?;" );

        stmt.setInt( 1, id );

        ResultSet rs = stmt.executeQuery();

        if ( rs.next() ) {

            l = new Locacao();
            Cliente c = new Cliente();
            Cidade cid = new Cidade();
            Estado e = new Estado();

            e.setId(rs.getInt("estado.id"));
            e.setNome(rs.getString("estado.nome"));
            e.setSigla(rs.getString("estado.sigla"));

            cid.setId(rs.getInt("cidade.id"));
            cid.setNome(rs.getString("cidade.nome"));
            cid.setEstado(e);

            c.setId(rs.getInt("cliente.id"));
            c.setNome(rs.getString("cliente.nome"));
            c.setSobrenome(rs.getString("cliente.sobrenome"));
            c.setDataNascimento(rs.getDate("cliente.dataNascimento"));
            c.setCpf(rs.getString("cliente.cpf"));
            c.setEmail(rs.getString("cliente.email"));
            c.setLogradouro(rs.getString("cliente.logradouro"));
            c.setNumero(rs.getString("cliente.numero"));
            c.setBairro(rs.getString("cliente.bairro"));
            c.setCep(rs.getString("cliente.cep"));
            c.setCidade(cid);

            l.setId(rs.getInt("locacao.id"));
            l.setDataInicio(rs.getDate("locacao.dataInicio"));
            l.setDataFim(rs.getDate("locacao.dataFim"));
            l.setCancelada(rs.getBoolean("locacao.cancelada"));
            l.setCliente(c);

        }

        rs.close();
        stmt.close();

        return l;

    }
    
}

