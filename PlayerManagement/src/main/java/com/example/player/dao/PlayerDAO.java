package com.example.player.dao;

import com.example.player.model.Player;
import com.example.player.model.PlayerIndex;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO {


    public List<PlayerIndex> findAllPlayerIndex() throws SQLException {
        List<PlayerIndex> list = new ArrayList<>();
        String sql = """
            SELECT pi.id, pi.player_id, pi.index_id, pi.value,
                   p.name AS player_name, p.age,
                   i.name AS index_name
            FROM player_index pi
            JOIN player p ON pi.player_id = p.player_id
            JOIN indexer i ON pi.index_id = i.index_id
            ORDER BY pi.id
            """;
        try (Connection cn = DBConnection.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                PlayerIndex pi = new PlayerIndex();
                pi.setId(rs.getInt("id"));
                pi.setPlayerId(rs.getInt("player_id"));
                pi.setIndexId(rs.getInt("index_id"));
                pi.setValue(rs.getFloat("value"));
                pi.setPlayerName(rs.getString("player_name"));
                pi.setPlayerAge(rs.getString("age"));
                pi.setIndexName(rs.getString("index_name"));
                list.add(pi);
            }
        }
        return list;
    }

    public PlayerIndex findPlayerIndexById(int id) throws SQLException {
        String sql = """
            SELECT pi.id, pi.player_id, pi.index_id, pi.value,
                   p.name AS player_name, p.age, i.name AS index_name
            FROM player_index pi
            JOIN player p ON pi.player_id = p.player_id
            JOIN indexer i ON pi.index_id = i.index_id
            WHERE pi.id = ?
            """;
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PlayerIndex pi = new PlayerIndex();
                    pi.setId(rs.getInt("id"));
                    pi.setPlayerId(rs.getInt("player_id"));
                    pi.setIndexId(rs.getInt("index_id"));
                    pi.setValue(rs.getFloat("value"));
                    pi.setPlayerName(rs.getString("player_name"));
                    pi.setPlayerAge(rs.getString("age"));
                    pi.setIndexName(rs.getString("index_name"));
                    return pi;
                }
            }
        }
        return null;
    }


    public int findOrCreatePlayer(Connection cn, String name, String age)
            throws SQLException {
        String find = "SELECT player_id FROM player WHERE name = ? AND age = ?";
        try (PreparedStatement ps = cn.prepareStatement(find)) {
            ps.setString(1, name);
            ps.setString(2, age);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("player_id");
            }
        }
        String insert = "INSERT INTO player (name, full_name, age) VALUES (?,?,?)";
        try (PreparedStatement ps = cn.prepareStatement(insert,
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, name);
            ps.setString(3, age);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Cannot create player");
    }

    public void insertPlayerIndex(Connection cn, int playerId, int indexId,
                                  float value) throws SQLException {
        String sql = "INSERT INTO player_index (player_id, index_id, value) VALUES (?,?,?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, playerId);
            ps.setInt(2, indexId);
            ps.setFloat(3, value);
            ps.executeUpdate();
        }
    }

    public void updatePlayerAndIndex(Connection cn, int piId, String name,
                                     String age, int indexId, float value) throws SQLException {
        int playerId;
        try (PreparedStatement ps = cn.prepareStatement(
                "SELECT player_id FROM player_index WHERE id = ?")) {
            ps.setInt(1, piId);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) throw new SQLException("Record not found: " + piId);
            playerId = rs.getInt("player_id");
        }
        try (PreparedStatement ps = cn.prepareStatement(
                "UPDATE player SET name=?, full_name=?, age=? WHERE player_id=?")) {
            ps.setString(1, name);
            ps.setString(2, name);
            ps.setString(3, age);
            ps.setInt(4, playerId);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = cn.prepareStatement(
                "UPDATE player_index SET index_id=?, value=? WHERE id=?")) {
            ps.setInt(1, indexId);
            ps.setFloat(2, value);
            ps.setInt(3, piId);
            ps.executeUpdate();
        }
    }

    public void deletePlayerById(int playerId) throws SQLException {
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(
                     "DELETE FROM player WHERE player_id = ?")) {
            ps.setInt(1, playerId);
            ps.executeUpdate();
        }
    }

    public Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }
}