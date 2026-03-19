package br.mackenzie.lab_7.dao;

import br.mackenzie.lab_7.model.Cracha;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CrachaDAO extends AbstractDAO<Cracha> {

    @Override
    public Cracha create(Cracha obj) throws SQLException {
        String sql = "INSERT INTO cracha (codigo, funcionario_id) VALUES (?, ?) RETURNING id";

        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, obj.getCodigo());
            ps.setInt(2, obj.getFuncionarioId()); // ✅ padrão Java

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                obj.setId(rs.getInt("id"));
            }

            return obj;
        }
    }

    @Override
    public Cracha read(int id) throws SQLException {
        String sql = "SELECT * FROM cracha WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Cracha c = new Cracha();
                c.setId(rs.getInt("id"));
                c.setCodigo(rs.getString("codigo"));
                c.setFuncionarioId(rs.getInt("funcionario_id")); // ⚠️ nome do banco
                return c;
            }

            return null;
        }
    }

    @Override
    public List<Cracha> readAll() throws SQLException {
        List<Cracha> lista = new ArrayList<>();
        String sql = "SELECT * FROM cracha";

        try (Connection conn = openConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Cracha c = new Cracha();
                c.setId(rs.getInt("id"));
                c.setCodigo(rs.getString("codigo"));
                c.setFuncionarioId(rs.getInt("funcionario_id")); // ⚠️ banco
                lista.add(c);
            }
        }

        return lista;
    }

    @Override
    public Cracha update(Cracha obj) throws SQLException {
        String sql = "UPDATE cracha SET codigo = ?, funcionario_id = ? WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, obj.getCodigo());
            ps.setInt(2, obj.getFuncionarioId()); // ✅ padrão Java
            ps.setInt(3, obj.getId());

            ps.executeUpdate();
            return obj;
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM cracha WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}