<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Create Category</title>
    <!-- Bootstrap 4 CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>

<!-- Navbar Bootstrap -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <!-- b4: navbar, navbar-expand-lg, navbar-dark, bg-dark -->
    <a class="navbar-brand" href="/categories">Category Manager</a>
</nav>

<div class="container mt-4">
    <!-- container: căn giữa nội dung -->
    <!-- mt-4: margin-top cách trên 1 khoảng -->
    <h2 class="mb-3">Add New Category</h2>

    <!-- Form thêm mới -->
    <form method="post" action="/categories/create">
        <!-- form-group: gom label + input -->
        <div class="form-group">
            <label>Name</label>
            <input type="text" name="cateName" class="form-control" required>
            <!-- form-control: style chuẩn cho input -->
        </div>

        <div class="form-group">
            <label>Description</label>
            <textarea name="description" class="form-control" rows="3"></textarea>
            <!-- textarea: ô nhập văn bản -->
            <!-- rows=3: cao 3 dòng -->
        </div>

        <div class="form-group">
            <label>Status</label><br>
            <!-- form-check: nhóm radio/checkbox -->
            <div class="form-check form-check-inline">
                <!-- form-check-inline: hiển thị cùng 1 hàng -->
                <input type="radio" name="status" value="true" class="form-check-input" checked>
                <label class="form-check-label">Active</label>
            </div>
            <div class="form-check form-check-inline">
                <input type="radio" name="status" value="false" class="form-check-input">
                <label class="form-check-label">Inactive</label>
            </div>
        </div>

        <!-- Nút submit + quay lại -->
        <button type="submit" class="btn btn-success">Save</button>
        <!-- btn btn-success: nút màu xanh -->
        <a href="/categories" class="btn btn-secondary">Back</a>
        <!-- btn-secondary: nút xám -->
    </form>
</div>

<!-- Bootstrap JS -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.5.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
