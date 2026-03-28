package com.example.player.service;

import com.example.player.dao.IndexerDAO;
import com.example.player.dao.PlayerDAO;
import com.example.player.model.Indexer;
import com.example.player.model.PlayerIndex;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PlayerService {

    private final PlayerDAO playerDAO = new PlayerDAO();
    private final IndexerDAO indexerDAO = new IndexerDAO();


    public List<PlayerIndex> getAllPlayerIndex() throws SQLException {
        return playerDAO.findAllPlayerIndex();
    }

    public PlayerIndex getPlayerIndexById(int id) throws SQLException {
        return playerDAO.findPlayerIndexById(id);
    }


    public String validate(String name, String age, int indexId, float value)
            throws SQLException {
        if (name == null || name.isBlank())
            return "Tên người chơi không được để trống.";
        if (age == null || age.isBlank())
            return "Tuổi không được để trống.";
        try {
            int ageInt = Integer.parseInt(age);
            if (ageInt <= 0 || ageInt > 100)
                return "Tuổi phải từ 1 đến 100.";
        } catch (NumberFormatException e) {
            return "Tuổi phải là số nguyên.";
        }

        Indexer indexer = indexerDAO.findById(indexId);
        if (indexer == null)
            return "Index không hợp lệ.";
        if (value < indexer.getValueMin() || value > indexer.getValueMax())
            return String.format("Giá trị '%s' phải trong khoảng [%.0f, %.0f].",
                    indexer.getName(), indexer.getValueMin(), indexer.getValueMax());

        return null;
    }


    public void addPlayer(String name, String age, int indexId, float value)
            throws SQLException {
        Connection cn = playerDAO.getConnection();
        cn.setAutoCommit(false);
        try {
            int playerId = playerDAO.findOrCreatePlayer(cn, name, age);
            playerDAO.insertPlayerIndex(cn, playerId, indexId, value);
            cn.commit();
        } catch (SQLException e) {
            cn.rollback();
            throw e;
        } finally {
            cn.setAutoCommit(true);
            cn.close();
        }
    }


    public void updatePlayer(int piId, String name, String age,
                             int indexId, float value) throws SQLException {
        Connection cn = playerDAO.getConnection();
        cn.setAutoCommit(false);
        try {
            playerDAO.updatePlayerAndIndex(cn, piId, name, age, indexId, value);
            cn.commit();
        } catch (SQLException e) {
            cn.rollback();
            throw e;
        } finally {
            cn.setAutoCommit(true);
            cn.close();
        }
    }


    public void deletePlayer(int playerId) throws SQLException {
        playerDAO.deletePlayerById(playerId);
    }
}