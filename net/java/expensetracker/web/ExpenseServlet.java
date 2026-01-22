package net.java.expensetracker.web;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.java.expensetracker.dao.ExpenseDAO;
import net.java.expensetracker.model.Expense;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;


@WebServlet("/ExpenseServlet")
public class ExpenseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ExpenseDAO expenseDAO;

    public ExpenseServlet() {
        this.expenseDAO = new ExpenseDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        System.out.println("doGet called with action: " + action);
        if (action == null) {
            action = "";
        }

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertExpense(request, response);
                    break;
                case "delete":
                    deleteExpense(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateExpense(request, response);
                    break;
                case "downloadCSV":
                    downloadCSV(request, response);
                    break;

                default:
                    listExpense(request, response);
                    break;
            }
        } catch (SQLException | IOException | ServletException ex) {
            ex.printStackTrace();
        }
    }

    private void listExpense(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        String nameFilter = request.getParameter("filterName");
        String dateFilter = request.getParameter("filterDate");
        String monthFilter = request.getParameter("month");

        System.out.println("FilterName: " + nameFilter);
        System.out.println("FilterDate: " + dateFilter);
        System.out.println("Month: " + monthFilter);

        List<Expense> listExpense;
        if ((nameFilter != null && !nameFilter.trim().isEmpty()) ||
                (dateFilter != null && !dateFilter.trim().isEmpty()) ||
                (monthFilter != null && !monthFilter.trim().isEmpty())) {
            listExpense = expenseDAO.getFilteredExpenses(nameFilter, dateFilter, monthFilter);
        } else {
            listExpense = expenseDAO.selectAllExpense();
        }
        request.setAttribute("listExpense", listExpense);
        RequestDispatcher dispatcher = request.getRequestDispatcher("ExpenseList.jsp");
        dispatcher.forward(request, response);
    }

    private void insertExpense(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        double amount = Double.parseDouble(request.getParameter("amount"));
        Date date = Date.valueOf(request.getParameter("date"));

        Expense newExpense = new Expense(name, description, quantity, amount, date);
        expenseDAO.insertExpense(newExpense);
        response.sendRedirect(request.getContextPath() + "/ExpenseServlet?action=list");
    }

    private void updateExpense(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        double amount = Double.parseDouble(request.getParameter("amount"));
        Date date = Date.valueOf(request.getParameter("date"));

        Expense updatedExpense = new Expense(id, name, description, quantity, amount, date);
        expenseDAO.updateExpense(updatedExpense);
        response.sendRedirect(request.getContextPath() + "/ExpenseServlet?action=list");
    }
    
    private void downloadCSV(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        System.out.println("downloadCSV method called"); // Debug print

        String nameFilter = request.getParameter("filterName");
        String dateFilter = request.getParameter("filterDate");
        String monthFilter = request.getParameter("month");

        List<Expense> expenses = expenseDAO.getFilteredExpenses(nameFilter, dateFilter, monthFilter);

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"expenses.csv\"");

        try (PrintWriter writer = response.getWriter()) {
            writer.println("ID,Name,Description,Quantity,Amount,Date");
            for (Expense e : expenses) {
                writer.printf("%d,%s,%s,%d,%.2f,%s\n",
                    e.getId(),
                    escapeForCSV(e.getName()),
                    escapeForCSV(e.getDescription()),
                    e.getQuantity(),
                    e.getAmount(),
                    e.getDate().toString());
            }
        }
    }

    private String escapeForCSV(String value) {
        if (value == null) return "";
        String escaped = value.replace("\"", "\"\"");
        if (escaped.contains(",") || escaped.contains("\"") || escaped.contains("\n")) {
            return "\"" + escaped + "\"";
        }
        return escaped;
    }



    private void deleteExpense(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        expenseDAO.deleteExpense(id);
        response.sendRedirect(request.getContextPath() + "/ExpenseServlet?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Expense existingExpense = expenseDAO.selectExpense(id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("ExpenseForm.jsp");
        request.setAttribute("expense", existingExpense);
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("ExpenseForm.jsp");
        dispatcher.forward(request, response);
    }
}