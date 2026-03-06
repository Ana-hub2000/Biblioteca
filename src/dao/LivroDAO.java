package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Livro;

public class LivroDAO {

    // INSERIR
    public boolean inserir(Livro livro) {
        boolean status = false;
        try {
            Connection conn = Conexao.conectar();
            String sql = "INSERT INTO livro (titulo, autor, ano, editora) VALUES (?, ?, ?, ?)";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, livro.getTitulo());
            st.setString(2, livro.getAutor());
            st.setInt(3, livro.getAno());
            st.setString(4, livro.getEditora());
            st.executeUpdate();
            status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // LISTAR
    public List<Livro> listar() {
        List<Livro> lista = new ArrayList<>();
        try {
            Connection conn = Conexao.conectar();
            String sql = "SELECT * FROM livro";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Livro livro = new Livro();
                livro.setId(rs.getInt("id"));
                livro.setTitulo(rs.getString("titulo"));
                livro.setAutor(rs.getString("autor"));
                livro.setAno(rs.getInt("ano"));
                livro.setEditora(rs.getString("editora"));
                lista.add(livro);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // ATUALIZAR
    public boolean atualizar(Livro livro) {
        boolean status = false;
        try {
            Connection conn = Conexao.conectar();
            String sql = "UPDATE livro SET titulo=?, autor=?, ano=?, editora=? WHERE id=?";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, livro.getTitulo());
            st.setString(2, livro.getAutor());
            st.setInt(3, livro.getAno());
            st.setString(4, livro.getEditora());
            st.setInt(5, livro.getId());
            st.executeUpdate();
            status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // DELETAR
    public boolean deletar(int id) {
        boolean status = false;
        try {
            Connection conn = Conexao.conectar();
            String sql = "DELETE FROM livro WHERE id=?";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1, id);
            st.executeUpdate();
            status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}