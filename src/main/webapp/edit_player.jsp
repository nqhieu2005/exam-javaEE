<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Edit Player</title>
  <style>
    body {
      font-family: sans-serif;
      margin: 20px;
      background-color: #f0f2f5;
    }
    .container {
      max-width: 600px;
      margin: 0 auto;
      background-color: #ffffff;
      padding: 20px;
      border-radius: 8px;
      box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
    }
    h1 {
      color: #d78f72;
      text-align: center;
      font-weight: bold;
    }
    .form-field {
      margin-bottom: 15px;
    }
    .form-field label {
      font-weight: bold;
      display: block;
      margin-bottom: 5px;
    }
    .form-field input, .form-field select {
      width: 100%;
      padding: 8px;
      border: 1px solid #ccc;
      border-radius: 4px;
      box-sizing: border-box; /* để input không tràn ra ngoài */
    }
    .form-actions {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    .form-actions button, .form-actions a {
      padding: 10px 20px;
      border: none;
      border-radius: 4px;
      cursor: pointer;
      text-decoration: none;
    }
    .update-button {
      background-color: #4a90e2;
      color: white;
    }
    .cancel-button {
      background-color: #f2f2f2;
      color: #333;
    }
  </style>
</head>
<body>
<div class="container">
  <h1>Edit Player Information</h1>

  <form action="player" method="post">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="playerId" value="${player.id}">

    <div class="form-field">
      <label for="playerName">Player name:</label>
      <input type="text" id="playerName" name="playerName" value="${player.name}" required>
    </div>

    <div class="form-field">
      <label for="playerAge">Player age:</label>
      <input type="text" id="playerAge" name="playerAge" value="${player.age}" required>
    </div>

    <div class="form-field">
      <label for="indexName">Index name:</label>
      <select id="indexName" name="indexName">
        <option value="speed" <c:if test="${player.indexerName eq 'speed'}">selected</c:if>>speed</option>
        <option value="strength" <c:if test="${player.indexerName eq 'strength'}">selected</c:if>>strength</option>
        <option value="accurate" <c:if test="${player.indexerName eq 'accurate'}">selected</c:if>>accurate</option>
      </select>
    </div>

    <div class="form-field">
      <label for="value">Value:</label>
      <input type="text" id="value" name="value" value="${player.value}" required>
    </div>

    <div class="form-actions">
      <button type="submit" class="update-button">Update</button>
      <a href="player" class="cancel-button">Cancel</a>
    </div>
  </form>
</div>
</body>
</html>