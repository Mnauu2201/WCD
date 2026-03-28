package com.example.player.service;

import com.example.player.dao.IndexerDAO;
import com.example.player.model.Indexer;
import java.sql.SQLException;
import java.util.List;

public class IndexerService {
    private final IndexerDAO indexerDAO = new IndexerDAO();

    public List<Indexer> getAllIndexers() throws SQLException {
        return indexerDAO.findAll();
    }

    public Indexer getIndexerById(int id) throws SQLException {
        return indexerDAO.findById(id);
    }
}