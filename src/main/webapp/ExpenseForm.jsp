<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>

<head>
    <title>Expense Tracker Application</title>
    <link rel="stylesheet"
        href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
        integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
        crossorigin="anonymous">
    <style>
        body {
            background: #f4f4f4;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .glass-card {
            background: rgba(255, 255, 255, 0.25);
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            border-radius: 16px;
            border: 1px solid rgba(255, 255, 255, 0.3);
            box-shadow: 0 8px 32px rgba(0, 0, 0, 0.15);
            padding: 30px;
        }

        label {
            color: black;
            font-weight: 500;
        }

        .navbar-brand h4,
        .nav-link {
            color: white !important;
        }

        .container {
            margin-top: 50px;
        }

        .navbar {
            width: 100%;
        }

        .btn-primary {
            background-color: #007BFF;
            border: none;
        }

        .btn-primary:hover {
            background-color: #0056b3;
        }

        h2 {
            font-weight: bold;
        }
    </style>
</head>

<body>

    <!-- Header -->
    <nav class="navbar navbar-expand-md navbar-dark" style="background-color: #007BFF;">
        <div class="container-fluid">
            <div class="navbar-brand">
                <h4 class="m-0">Expense Tracker App</h4>
            </div>
            <ul class="navbar-nav ml-auto">
                <li class="nav-item">
                     <a href="${pageContext.request.contextPath}/ExpenseServlet?action=list" class="nav-link">Expenses</a>


                </li>
            </ul>
        </div>
    </nav>

    <!-- Form Container -->
    <div class="container col-md-6">
        <div class="glass-card mt-5">
            <form action="${pageContext.request.contextPath}/ExpenseServlet" method="post">

                <c:if test="${expense != null}">
                    <input type="hidden" name="id" value="${expense.id}" />
                    <input type="hidden" name="action" value="update" />
                </c:if>
                <c:if test="${expense == null}">
                    <input type="hidden" name="action" value="insert" />
                </c:if>

                <h2 class="text-center mb-4">
                    <c:if test="${expense != null}">Edit Expense</c:if>
                    <c:if test="${expense == null}">Add New Expense</c:if>
                </h2>

                <fieldset class="form-group">
                    <label>Name</label>
                    <input type="text" value="<c:out value='${expense.name}' />"
                        class="form-control" name="name" required="required">
                </fieldset>

                <fieldset class="form-group">
                    <label>Description</label>
                    <input type="text" value="<c:out value='${expense.description}' />"
                        class="form-control" name="description" required="required">
                </fieldset>

                <fieldset class="form-group">
                    <label>Quantity</label>
                    <input type="number" value="<c:out value='${expense.quantity}' />"
                        class="form-control" name="quantity" required="required">
                </fieldset>

                <fieldset class="form-group">
                    <label>Amount</label>
                    <input type="number" step="0.01" value="<c:out value='${expense.amount}' />"
                        class="form-control" name="amount" required="required">
                </fieldset>

                <fieldset class="form-group">
                    <label>Date</label>
                    <input type="date" value="<c:out value='${expense.date}' />"
                        class="form-control" name="date" required="required">
                </fieldset>

                <button type="submit" class="btn btn-primary btn-block mt-4">Save</button>
            </form>
        </div>
    </div>

</body>

</html>
