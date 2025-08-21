package com.example.examjavaee.controller;


import com.example.examjavaee.dao.PlayerDAO;
import com.example.examjavaee.model.Player;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/player")
public class PlayerServlet extends HttpServlet {
    private PlayerDAO playerDAO;

    public void init() {
        playerDAO = new PlayerDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "delete":
                int playerIdToDelete = Integer.parseInt(request.getParameter("id"));
                playerDAO.deletePlayer(playerIdToDelete);
                response.sendRedirect("player");
                break;
            case "edit":
                int playerIdToEdit = Integer.parseInt(request.getParameter("id"));
                Player existingPlayer = playerDAO.getPlayerById(playerIdToEdit);
                request.setAttribute("player", existingPlayer);
                request.getRequestDispatcher("/edit_player.jsp").forward(request, response);
                break;
            default: // list
                List<Player> playerList = playerDAO.getAllPlayers();
                request.setAttribute("playerList", playerList);
                request.getRequestDispatcher("/player_info.jsp").forward(request, response);
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("add".equals(action)) {
            String playerName = request.getParameter("playerName");
            String playerAge = request.getParameter("playerAge");
            String indexName = request.getParameter("indexName");
            float value = Float.parseFloat(request.getParameter("value"));

            if (playerName != null && !playerName.isEmpty() && playerAge != null && !playerAge.isEmpty()) {
                Player newPlayer = new Player();
                newPlayer.setName(playerName);
                newPlayer.setAge(playerAge);
                newPlayer.setIndexerName(indexName);
                newPlayer.setValue(value);
                try {
                    playerDAO.addPlayer(newPlayer);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        } else if ("update".equals(action)) {
            int playerId = Integer.parseInt(request.getParameter("playerId"));
            String playerName = request.getParameter("playerName");
            String playerAge = request.getParameter("playerAge");
            String indexName = request.getParameter("indexName");
            float value = Float.parseFloat(request.getParameter("value"));

            if (playerName != null && !playerName.isEmpty() && playerAge != null && !playerAge.isEmpty()) {
                Player updatedPlayer = new Player();
                updatedPlayer.setId(playerId);
                updatedPlayer.setName(playerName);
                updatedPlayer.setAge(playerAge);
                updatedPlayer.setIndexerName(indexName);
                updatedPlayer.setValue(value);
                playerDAO.updatePlayer(updatedPlayer);
            }
        }
        response.sendRedirect("player");
    }
}