<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Player Information</title>
    <style>
        body {
            font-family: sans-serif;
            margin: 20px;
            background-color: #f0f2f5;
        }
        .container {
            max-width: 800px;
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
        .form-group {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
            margin-bottom: 20px;
        }
        .form-field {
            display: flex;
            flex-direction: column;
        }
        .form-field label {
            font-weight: bold;
            margin-bottom: 5px;
        }
        .form-field input, .form-field select {
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        .add-button-container {
            grid-column: 2;
            display: flex;
            justify-content: flex-end;
            align-items: flex-end;
        }
        .add-button {
            background-color: #d78f72;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .add-button:hover {
            opacity: 0.8;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background-color: #fff;
        }
        th, td {
            padding: 10px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        thead th {
            background-color: #d78f72;
            color: white;
            font-weight: bold;
        }
        tbody tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        .actions-cell {
            text-align: center;
        }
        .actions-cell a {
            color: #4a90e2;
            margin: 0 5px;
            text-decoration: none;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Player Information</h1>

    <form action="player" method="post">
        <input type="hidden" name="action" value="add">
        <div class="form-group">
            <div class="form-field">
                <label for="playerName">Player name</label>
                <input type="text" id="playerName" name="playerName" required>
            </div>
            <div class="form-field">
                <label for="playerAge">Player age</label>
                <input type="text" id="playerAge" name="playerAge" required>
            </div>
            <div class="form-field">
                <label for="indexName">Index name</label>
                <select id="indexName" name="indexName">
                    <option value="speed">speed</option>
                    <option value="strength">strength</option>
                    <option value="accurate">accurate</option>
                </select>
            </div>
            <div class="form-field">
                <label for="value">Value</label>
                <input type="text" id="value" name="value" required>
            </div>
            <div class="add-button-container">
                <button type="submit" class="add-button">Add</button>
            </div>
        </div>
    </form>

    <table>
        <thead>
        <tr>
            <th>Id</th>
            <th>Player name</th>
            <th>Player age</th>
            <th>Index name</th>
            <th>Value</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="player" items="${playerList}">
            <tr>
                <td>${player.id}</td>
                <td>${player.name}</td>
                <td>${player.age}</td>
                <td>${player.indexerName}</td>
                <td><fmt:formatNumber value="${player.value}" pattern="#"/></td>
                <td class="actions-cell">
                    <a href="player?action=edit&id=${player.id}"><img src="https://img.icons8.com/ios-glyphs/18/000000/edit--v1.png" alt="Edit"/></a>
                    <a href="player?action=delete&id=${player.id}" onclick="return confirm('Are you sure you want to delete this player?');"><img src="https://img.icons8.com/ios-glyphs/18/000000/trash--v1.png" alt="Delete"/></a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>