package br.mackenzie.lab_7.dao;

import br.mackenzie.lab_7.model.Funcionario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO extends AbstractDAO<Funcionario> {

    @Override
    public Funcionario create(Funcionario obj) throws SQLException {
        String sql = "INSERT INTO funcionario (nome, cargo) VALUES (?, ?) RETURNING id";

        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, obj.getNome());
            ps.setString(2, obj.getCargo());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                obj.setId(rs.getInt("id"));
            }

            return obj;
        }
    }

    @Override
    public Funcionario read(int id) throws SQLException {
        String sql = "SELECT * FROM funcionario WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id"));
                f.setNome(rs.getString("nome"));
                f.setCargo(rs.getString("cargo"));
                return f;
            }

            return null;
        }
    }

    @Override
    public List<Funcionario> readAll() throws SQLException {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionario";

        try (Connection conn = openConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id"));
                f.setNome(rs.getString("nome"));
                f.setCargo(rs.getString("cargo"));
                lista.add(f);
            }
        }

        return lista;
    }

    @Override
    public Funcionario update(Funcionario obj) throws SQLException {
        String sql = "UPDATE funcionario SET nome = ?, cargo = ? WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, obj.getNome());
            ps.setString(2, obj.getCargo());
            ps.setInt(3, obj.getId());

            ps.executeUpdate();
            return obj;
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM funcionario WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}