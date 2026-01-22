package net.java.expensetracker.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import net.java.expensetracker.model.Expense;

public class ExpenseDAO {
    private String jdbcURL = "jdbc:mysql://localhost/student?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    private String jdbcUsername = "root";
    private String jdbcPassword = "Selva123";

    private static final String INSERT_HOME_SQL =
        "INSERT INTO home (name, description, quantity, amount, date) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_HOME_BY_ID =
        "SELECT id, name, description, quantity, amount, date FROM home WHERE id = ?";
    private static final String UPDATE_HOME_SQL =
        "UPDATE home SET name = ?, description = ?, quantity = ?, amount = ?, date = ? WHERE id = ?";
    private static final String DELETE_HOME_SQL =
        "DELETE FROM home WHERE id = ?";

    protected Connection getConnection() throws SQLException {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
            System.out.println("Database connected: " + connection);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public void insertExpense(Expense expense) throws SQLException {
        System.out.println("Inserting Expense: " + expense.getName());
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_HOME_SQL)) {
            preparedStatement.setString(1, expense.getName());
            preparedStatement.setString(2, expense.getDescription());
            preparedStatement.setInt(3, expense.getQuantity());
            preparedStatement.setDouble(4, expense.getAmount());
            preparedStatement.setDate(5, expense.getDate());
            preparedStatement.executeUpdate();
            System.out.println("Expense inserted successfully");
        }
    }

    public boolean updateExpense(Expense expense) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_HOME_SQL)) {
            statement.setString(1, expense.getName());
            statement.setString(2, expense.getDescription());
            statement.setInt(3, expense.getQuantity());
            statement.setDouble(4, expense.getAmount());
            statement.setDate(5, expense.getDate());
            statement.setInt(6, expense.getId());
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    public Expense selectExpense(int id) throws SQLException {
        Expense expense = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_HOME_BY_ID)) {
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                String description = rs.getString("description");
                int quantity = rs.getInt("quantity");
                double amount = rs.getDouble("amount");
                Date date = rs.getDate("date");
                expense = new Expense(id, name, description, quantity, amount, date);
            }
        }
        return expense;
    }

    public List<Expense> getFilteredExpenses(String name, String date, String month) throws SQLException {
        List<Expense> expenses = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM home WHERE 1=1");
        if (name != null && !name.trim().isEmpty()) {
            sql.append(" AND name LIKE ?");
        }
        if (date != null && !date.trim().isEmpty()) {
            sql.append(" AND date = ?");
        }
        if (month != null && !month.trim().isEmpty()) {
            sql.append(" AND MONTH(date) = ?");
        }
        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql.toString())) {
            int paramIndex = 1;
            if (name != null && !name.trim().isEmpty()) {
                pstmt.setString(paramIndex++, "%" + name + "%");
            }
            if (date != null && !date.trim().isEmpty()) {
                pstmt.setString(paramIndex++, date);
            }
            if (month != null && !month.trim().isEmpty()) {
                pstmt.setInt(paramIndex++, Integer.parseInt(month));
            }
            System.out.println("Running SQL: " + sql + " with params: name=" + name + ", date=" + date + ", month=" + month);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String rName = rs.getString("name");
                String description = rs.getString("description");
                int quantity = rs.getInt("quantity");
                double amount = rs.getDouble("amount");
                Date rDate = rs.getDate("date");
                expenses.add(new Expense(id, rName, description, quantity, amount, rDate));
            }
        }
        return expenses;
    }

    public List<Expense> selectAllExpense() throws SQLException {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM home";
        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String rName = rs.getString("name");
                String description = rs.getString("description");
                int quantity = rs.getInt("quantity");
                double amount = rs.getDouble("amount");
                Date rDate = rs.getDate("date");
                expenses.add(new Expense(id, rName, description, quantity, amount, rDate));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
        return expenses;
    }

    public boolean deleteExpense(int id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_HOME_SQL)) {
            statement.setInt(1, id);
            rowDeleted = statement.executeUpdate() > 0;
        }
        return rowDeleted;
    }
}
