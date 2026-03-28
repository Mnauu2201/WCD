package com.example.player.controller;

import com.example.player.model.PlayerIndex;
import com.example.player.service.IndexerService;
import com.example.player.service.PlayerService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/player")
public class PlayerServlet extends HttpServlet {

    private final PlayerService playerService   = new PlayerService();
    private final IndexerService indexerService = new IndexerService();

    // ── GET ───────────────────────────────────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "edit" -> {
                    int id = Integer.parseInt(req.getParameter("id"));
                    PlayerIndex pi = playerService.getPlayerIndexById(id);
                    req.setAttribute("editItem", pi);
                    req.setAttribute("indexers", indexerService.getAllIndexers());
                    req.getRequestDispatcher("/views/edit.jsp").forward(req, resp);
                }
                case "delete" -> {
                    int playerId = Integer.parseInt(req.getParameter("playerId"));
                    playerService.deletePlayer(playerId);
                    resp.sendRedirect(req.getContextPath() + "/player");
                }
                default -> showList(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", "Lỗi: " + e.getMessage());
            try { showList(req, resp); } catch (Exception ex) { throw new ServletException(ex); }
        }
    }

    // ── POST ──────────────────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String action    = req.getParameter("action");
        String name      = req.getParameter("playerName").trim();
        String age       = req.getParameter("playerAge").trim();
        String indexStr  = req.getParameter("indexId");
        String valueStr  = req.getParameter("value");

        int   indexId = 0;
        float value   = 0;
        try {
            indexId = Integer.parseInt(indexStr);
            value   = Float.parseFloat(valueStr);
        } catch (NumberFormatException ignored) {}

        try {
            // --- Validate (Yêu cầu 6) ---
            String error = playerService.validate(name, age, indexId, value);
            if (error != null) {
                req.setAttribute("error", error);
                showList(req, resp);
                return;
            }

            // --- Xử lý nghiệp vụ ---
            if ("update".equals(action)) {
                int piId = Integer.parseInt(req.getParameter("id"));
                playerService.updatePlayer(piId, name, age, indexId, value);
            } else {
                playerService.addPlayer(name, age, indexId, value);
            }
            resp.sendRedirect(req.getContextPath() + "/player");

        } catch (Exception e) {
            req.setAttribute("error", "Lỗi hệ thống: " + e.getMessage());
            try { showList(req, resp); } catch (Exception ex) { throw new ServletException(ex); }
        }
    }

    // ── Helper ────────────────────────────────────────────
    private void showList(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        req.setAttribute("players",  playerService.getAllPlayerIndex());
        req.setAttribute("indexers", indexerService.getAllIndexers());
        req.getRequestDispatcher("/views/index.jsp").forward(req, resp);
    }
}