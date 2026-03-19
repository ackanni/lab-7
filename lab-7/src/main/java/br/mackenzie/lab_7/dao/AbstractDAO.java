package br.mackenzie.lab_7.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public abstract class AbstractDAO<T> {

    private static final String URL ="jdbc:postgresql://aws-0-us-west-2.pooler.supabase.com:5432/postgres?sslmode=require";
    private static final String USER ="postgres.bjvqnljxgklwdsrhymlz";
    private static final String PASSWORD ="z5JCF0BIgZNU8Lv1";

    protected Connection openConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public abstract T create(T obj) throws SQLException;

    public abstract T read(int id) throws SQLException;

    public abstract List<T> readAll() throws SQLException;

    public abstract T update(T obj) throws SQLException;

    public abstract void delete(int id) throws SQLException;
}