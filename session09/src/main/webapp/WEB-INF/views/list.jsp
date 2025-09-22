<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Category List</title>
    <!-- Bootstrap 4 CSS -->
    <!-- Lệnh gọi Bootstrap: thêm link này thì mới dùng được class b4 (navbar, btn, table...) -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>

<!-- Navbar Bootstrap -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <!-- b4: navbar, navbar-expand-lg, navbar-dark, bg-dark -->
    <!-- navbar: thanh điều hướng -->
    <!-- navbar-expand-lg: responsive (mở rộng khi màn hình to) -->
    <!-- navbar-dark bg-dark: chữ sáng, nền tối -->
    <a class="navbar-brand" href="/categories">Category Manager</a>
    <!-- navbar-brand: logo/tên ứng dụng -->
    <div class="collapse navbar-collapse">
        <ul class="navbar-nav ml-auto">
            <!-- navbar-nav: danh sách menu -->
            <!-- ml-auto: đẩy menu sang phải -->
            <li class="nav-item">
                <a href="/categories/create" class="btn btn-success">+ Add Category</a>
                <!-- btn btn-success: nút màu xanh (thêm mới) -->
            </li>
        </ul>
    </div>
</nav>

<div class="container mt-4">
    <!-- container: căn giữa, có padding -->
    <!-- mt-4: margin-top cách trên 1 khoảng -->
    <h2 class="mb-3">List of Categories</h2>

    <!-- Form search -->
    <form method="get" action="/categories" class="form-inline mb-3">
        <!-- form-inline: các input/btn hiển thị trên 1 dòng -->
        <input type="text" name="search" class="form-control mr-2"
               placeholder="Search by name" value="${search}">
        <!-- form-control: style input -->
        <!-- mr-2: margin-right 1 khoảng -->
        <button type="submit" class="btn btn-primary">Search</button>
        <!-- btn btn-primary: nút xanh dương -->
    </form>

    <!-- Bảng hiển thị -->
    <table class="table table-bordered table-striped">
        <!-- table: bảng cơ bản -->
        <!-- table-bordered: bảng có viền -->
        <!-- table-striped: kẻ sọc xen kẽ -->
        <thead class="thead-dark">
        <!-- thead-dark: header nền đen -->
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Description</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="cate" items="${categories}">
            <tr>
                <td>${cate.cateId}</td>
                <td>${cate.cateName}</td>
                <td>${cate.description}</td>
                <td>
                    <c:choose>
                        <c:when test="${cate.status}">Active</c:when>
                        <c:otherwise>Inactive</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <a href="/categories/edit/${cate.cateId}" class="btn btn-warning btn-sm">Edit</a>
                    <!-- btn-warning: nút vàng (sửa) -->
                    <!-- btn-sm: nút nhỏ -->
                    <a href="/categories/delete/${cate.cateId}" class="btn btn-danger btn-sm"
                       onclick="return confirm('Are you sure to delete?')">Delete</a>
                    <!-- btn-danger: nút đỏ (xóa) -->
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <!-- Phân trang -->
    <nav>
        <ul class="pagination">
            <!-- pagination: nhóm nút phân trang -->
            <c:forEach var="i" begin="1" end="${totalPages}">
                <li class="page-item ${i == currentPage ? 'active' : ''}">
                    <!-- page-item: 1 item trong pagination -->
                    <!-- active: tô màu trang hiện tại -->
                    <a class="page-link"
                       href="/categories?page=${i}&size=5&search=${search}">${i}</a>
                    <!-- page-link: style cho link trong phân trang -->
                </li>
            </c:forEach>
        </ul>
    </nav>
</div>

<!-- Bootstrap JS -->
<!-- Bắt buộc phải có jQuery + bootstrap.bundle.js để navbar, modal... chạy -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.5.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
