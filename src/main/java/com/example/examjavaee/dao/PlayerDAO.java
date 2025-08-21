package com.example.examjavaee.dao;

import com.example.examjavaee.model.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO {

    public List<Player> getAllPlayers() {
        List<Player> players = new ArrayList<>();
        String sql = "SELECT p.player_id, p.name, p.age, i.name AS index_name, pi.value " +
                "FROM player p " +
                "JOIN player_index pi ON p.player_id = pi.player_id " +
                "JOIN indexer i ON pi.index_id = i.index_id " +
                "ORDER BY p.player_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Player player = new Player();
                player.setId(rs.getInt("player_id"));
                player.setName(rs.getString("name"));
                player.setAge(rs.getString("age"));
                player.setIndexerName(rs.getString("index_name"));
                player.setValue(rs.getFloat("value"));
                players.add(player);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return players;
    }

    public void addPlayer(Player player) throws SQLException {
        int indexId = getIndexIdByName(player.getIndexerName());
        Connection conn = null;
        PreparedStatement stmtPlayer = null;
        PreparedStatement stmtPlayerIndex = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            String insertPlayerSQL = "INSERT INTO player(name, full_name, age, index_id) VALUES (?, ?, ?, ?)";
            stmtPlayer = conn.prepareStatement(insertPlayerSQL, Statement.RETURN_GENERATED_KEYS);
            stmtPlayer.setString(1, player.getName());
            stmtPlayer.setString(2, player.getName());
            stmtPlayer.setString(3, player.getAge());
            stmtPlayer.setInt(4, indexId);
            stmtPlayer.executeUpdate();

            ResultSet generatedKeys = stmtPlayer.getGeneratedKeys();
            int newPlayerId = 0;
            if (generatedKeys.next()) {
                newPlayerId = generatedKeys.getInt(1);
            }

            String insertPlayerIndexSQL = "INSERT INTO player_index(player_id, index_id, value) VALUES (?, ?, ?)";
            stmtPlayerIndex = conn.prepareStatement(insertPlayerIndexSQL);
            stmtPlayerIndex.setInt(1, newPlayerId);
            stmtPlayerIndex.setInt(2, indexId);
            stmtPlayerIndex.setFloat(3, player.getValue());
            stmtPlayerIndex.executeUpdate();

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (stmtPlayerIndex != null) stmtPlayerIndex.close();
            if (stmtPlayer != null) stmtPlayer.close();
            if (conn != null) conn.close();
        }
    }

    public void updatePlayer(Player player) {
        int indexId = getIndexIdByName(player.getIndexerName());
        String updatePlayerSQL = "UPDATE player SET name = ?, age = ?, index_id = ? WHERE player_id = ?";
        String updatePlayerIndexSQL = "UPDATE player_index SET value = ? WHERE player_id = ? AND index_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmtPlayer = conn.prepareStatement(updatePlayerSQL);
             PreparedStatement stmtPlayerIndex = conn.prepareStatement(updatePlayerIndexSQL)) {

            conn.setAutoCommit(false);

            stmtPlayer.setString(1, player.getName());
            stmtPlayer.setString(2, player.getAge());
            stmtPlayer.setInt(3, indexId);
            stmtPlayer.setInt(4, player.getId());
            stmtPlayer.executeUpdate();

            stmtPlayerIndex.setFloat(1, player.getValue());
            stmtPlayerIndex.setInt(2, player.getId());
            stmtPlayerIndex.setInt(3, indexId);
            stmtPlayerIndex.executeUpdate();

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePlayer(int playerId) {
        String deletePlayerIndexSQL = "DELETE FROM player_index WHERE player_id = ?";
        String deletePlayerSQL = "DELETE FROM player WHERE player_id = ?";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmtPlayerIndex = conn.prepareStatement(deletePlayerIndexSQL)) {
                stmtPlayerIndex.setInt(1, playerId);
                stmtPlayerIndex.executeUpdate();
            }

            try (PreparedStatement stmtPlayer = conn.prepareStatement(deletePlayerSQL)) {
                stmtPlayer.setInt(1, playerId);
                stmtPlayer.executeUpdate();
            }
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public int getIndexIdByName(String indexName) {
        String sql = "SELECT index_id FROM indexer WHERE name = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, indexName);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("index_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public Player getPlayerById(int playerId) {
        String sql = "SELECT p.player_id, p.name, p.age, i.name AS index_name, pi.value " +
                "FROM player p " +
                "JOIN player_index pi ON p.player_id = pi.player_id " +
                "JOIN indexer i ON pi.index_id = i.index_id " +
                "WHERE p.player_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, playerId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Player player = new Player();
                player.setId(rs.getInt("player_id"));
                player.setName(rs.getString("name"));
                player.setAge(rs.getString("age"));
                player.setIndexerName(rs.getString("index_name"));
                player.setValue(rs.getFloat("value"));
                return player;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}