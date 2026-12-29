package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static final String DATABASE_URL = "jdbc:sqlite:baza.db";
    private Database() {}

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL);
    }

    public static void kreirajTabeleAkoNePostoje() {
        String osobaSql = "CREATE TABLE IF NOT EXISTS Osoba (" +
                "id INTEGER PRIMARY KEY, ime TEXT NOT NULL, prezime TEXT, adresa TEXT, " +
                "datumRodjenja TEXT, maticniBroj TEXT, uloga TEXT)";
        String predmetSql = "CREATE TABLE IF NOT EXISTS Predmet (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, naziv TEXT NOT NULL, ects REAL NOT NULL)";
        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(osobaSql);
            stmt.execute(predmetSql);
        } catch (SQLException e) {
            throw new IllegalStateException("Ne mogu kreirati tabele: " + e.getMessage(), e);
        }
    }
}
