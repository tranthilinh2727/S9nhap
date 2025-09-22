package com.ra.session09.controller;

import com.ra.session09.Model.Entity.CategoryEntity;
import com.ra.session09.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller // Đánh dấu class là controller
@RequestMapping("/categories") // URL bắt đầu bằng /categories
public class CategoryController {

    @Autowired
    private CategoryService categoryService; // Inject service để gọi xuống DB

    // Hiển thị danh sách category + phân trang + search
    @GetMapping
    public String listCategories(Model model,
                                 @RequestParam(defaultValue = "1") int page,   // trang bắt đầu
                                 @RequestParam(defaultValue = "5") int size,   // số bản ghi mỗi trang
                                 @RequestParam(required = false) String search) { // từ khóa tìm kiếm (có thể null)

        int offset = (page - 1) * size; // tính vị trí bắt đầu
        List<CategoryEntity> categories = categoryService.findAll(offset, size, search); // gọi service lấy danh sách

        long totalElements = categoryService.countTotalElements(search); // tổng số phần tử
        int totalPages = (int) Math.ceil((double) totalElements / size);  // tổng số trang

        // Đẩy dữ liệu ra view (JSP)
        model.addAttribute("categories", categories);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("search", search);

        return "list"; // chuyển đến file list.jsp
    }
    /*
     * Lý thuyết: @RequestParam dùng để nhận tham số query (?page=..&size=..)
     * Model giúp truyền dữ liệu sang JSP.
     */

    // Hiển thị form thêm mới
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("category", new CategoryEntity()); // đẩy object rỗng ra form
        return "create"; // sang trang create.jsp
    }
    /*
     * Lý thuyết: ModelAttribute trong form sẽ map dữ liệu người dùng nhập vào object.
     */

    // Xử lý thêm mới
    @PostMapping("/create")
    public String createCategory(CategoryEntity category) {
        categoryService.save(category); // gọi service để lưu vào DB
        return "redirect:/categories";  // redirect: chuyển hướng đến URL /categories
    }
    /*
     * Lý thuyết: redirect giúp gọi lại 1 request mới (GET /categories), tránh lỗi F5 bị thêm trùng.
     */

    // Hiển thị form sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") long id, Model model) {
        CategoryEntity category = categoryService.findById(id); // tìm theo id
        model.addAttribute("category", category);
        return "edit"; // edit.jsp nằm trực tiếp trong /WEB-INF/views/
    }
    /*
     * Lý thuyết: @PathVariable dùng để lấy biến trên URL (/edit/3 => id=3).
     */

    // Xử lý cập nhật
    @PostMapping("/edit/{id}")
    public String updateCategory(@PathVariable("id") long id,
                                 @ModelAttribute("category") CategoryEntity category) {
        category.setCateId(id); // giữ nguyên id
        categoryService.save(category); // gọi save (saveOrUpdate)
        return "redirect:/categories";
    }
    /*
     * Lý thuyết: @ModelAttribute tự map dữ liệu form vào object.
     */

    // Xóa
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable("id") long id) {
        categoryService.delete(id); // gọi service xóa
        return "redirect:/categories"; // sau khi xóa thì quay lại danh sách
    }
    /*
     * Lý thuyết: redirect dùng để chuyển hướng request mới, đảm bảo không load lại form cũ.
     */
}
