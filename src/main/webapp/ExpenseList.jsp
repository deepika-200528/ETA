<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>

<head>
    <title>Expense Tracker Application</title>
    <link rel="stylesheet"
        href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
        integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
        crossorigin="anonymous">
</head>

<body>

    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color: #007BFF">
            <div>
                <h4 class="navbar-brand">Expense Tracker Application</h4>
            </div>
            <ul class="navbar-nav">
                <li><a href="ExpenseServlet?action=list" class="nav-link">Expenses</a></li>
            </ul>
        </nav>
    </header>

    <br>

    <div class="container">
        <h3 class="text-center">List of Expenses</h3>
        <hr>

        

        <!-- 🔍 Filter Form -->
        <form method="get" action="${pageContext.request.contextPath}/ExpenseServlet" class="form-inline mb-3">
            <input type="hidden" name="action" value="list" />
            <input type="text" name="filterName" class="form-control mr-2" placeholder="Filter by Name" value="${param.filterName}" />
            <input type="date" name="filterDate" class="form-control mr-2" value="${param.filterDate}" />
  <select name="month" class="form-control mr-2">
    <option value="">All</option>
    <option value="1">Jan</option>
    <option value="2">Feb</option>
    <option value="3">Mar</option>
    <option value="4">April</option>
    <option value="5">May</option>
    <option value="6">June</option>
    <option value="7">July</option>
    <option value="8">Aug</option>
    <option value="9">Sep</option>
    <option value="10">Oct</option>
    <option value="11">Nov</option>
    <option value="12">Dec</option>
  </select>
  
            <button type="submit" class="btn btn-primary">Filter</button>
           <a href="${pageContext.request.contextPath}/ExpenseServlet?action=list" class="btn btn-secondary ml-2">Reset</a>


        </form>

        <div class="text-left mb-3">
            <a href="?action=new" class="btn btn-success">Add Expense</a>
        </div>

        <!-- 💰 Expense Table -->
        <table class="table table-bordered">
            <thead class="thead-light">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Description</th>
                    <th>Quantity</th>
                    <th>Amount</th>
                    <th>Date</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:set var="totalAmount" value="0" />
                <c:forEach var="expense" items="${listExpense}">
                    <tr>
                        <td><c:out value="${expense.id}" /></td>
                        <td><c:out value="${expense.name}" /></td>
                        <td><c:out value="${expense.description}" /></td>
                        <td><c:out value="${expense.quantity}" /></td>
                        <td><c:out value="${expense.amount}" /></td>
                        <td><c:out value="${expense.date}" /></td>
                        <td>
                            <a href="?action=edit&id=${expense.id}">✏</a>
                            &nbsp;&nbsp;
                            <a href="?action=delete&id=${expense.id}" onclick="return confirm('Are you sure you want to delete this Expense?');">🗑</a>
                        </td>
                    </tr>
                    <c:set var="totalAmount" value="${totalAmount + expense.amount}" />
                </c:forEach>

                <!-- ➕ Total Row -->
                <tr class="table-info font-weight-bold">
                    <td colspan="4"></td>
                    <td><strong>Total: ₹ <fmt:formatNumber value="${totalAmount}" type="number" minFractionDigits="2" /></strong></td>
                    <td colspan="2"></td>
                </tr>
            </tbody>
        </table>
       <!-- Download Button -->
<a href="${pageContext.request.contextPath}/ExpenseServlet?action=downloadCSV&filterName=${param.filterName}&filterDate=${param.filterDate}&month=${param.month}" 
   class="btn btn-info mb-3">
    Download CSV
</a>
        
    </div>
</body>

</html>