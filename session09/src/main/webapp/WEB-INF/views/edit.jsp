<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Category</title>
    <!-- Bootstrap 4 CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <!-- b4: navbar navbar-expand-lg navbar-dark bg-dark -->
    <a class="navbar-brand" href="/categories">Category Manager</a>
</nav>

<div class="container mt-4">
    <h2 class="mb-3">Edit Category</h2>

    <!-- Form sửa: truyền id lên url -->
    <form method="post" action="/categories/edit/${category.cateId}">
        <!-- Name -->
        <div class="form-group">
            <label>Name</label>
            <input type="text" name="cateName" class="form-control"
                   value="${category.cateName}" required>
            <!-- value= load dữ liệu từ category -->
        </div>

        <!-- Description -->
        <div class="form-group">
            <label>Description</label>
            <textarea name="description" class="form-control" rows="3">${category.description}</textarea>
        </div>

        <!-- Status -->
        <div class="form-group">
            <label>Status</label><br>
            <div class="form-check form-check-inline">
                <input type="radio" name="status" value="true" class="form-check-input"
                       <c:if test="${category.status}">checked</c:if>>
                <label class="form-check-label">Active</label>
            </div>
            <div class="form-check form-check-inline">
                <input type="radio" name="status" value="false" class="form-check-input"
                       <c:if test="${!category.status}">checked</c:if>>
                <label class="form-check-label">Inactive</label>
            </div>
        </div>

        <!-- Nút -->
        <button type="submit" class="btn btn-primary">Update</button>
        <!-- btn-primary: nút xanh đậm -->
        <a href="/categories" class="btn btn-secondary">Back</a>
    </form>
</div>

<!-- Bootstrap JS -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.5.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
