package com.example.player.dao;

import com.example.player.model.Indexer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IndexerDAO {

    public List<Indexer> findAll() throws SQLException {
        List<Indexer> list = new ArrayList<>();
        String sql = "SELECT * FROM indexer";
        try (Connection cn = DBConnection.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Indexer(
                        rs.getInt("index_id"),
                        rs.getString("name"),
                        rs.getFloat("valueMin"),
                        rs.getFloat("valueMax")
                ));
            }
        }
        return list;
    }

    public Indexer findById(int id) throws SQLException {
        String sql = "SELECT * FROM indexer WHERE index_id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Indexer(
                            rs.getInt("index_id"),
                            rs.getString("name"),
                            rs.getFloat("valueMin"),
                            rs.getFloat("valueMax")
                    );
                }
            }
        }
        return null;
    }
}