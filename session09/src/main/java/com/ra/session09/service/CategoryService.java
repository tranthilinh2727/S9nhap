package com.ra.session09.service;

import com.ra.session09.Model.Entity.CategoryEntity;
import com.ra.session09.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service //Đánh dấu tầng Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository; //Inject Repository
    //Lấy danh sách Categpry phân trang
public List<CategoryEntity> findAll(int ofset, int limit, String search) {
    return categoryRepository.findAll(ofset,limit,search);
}
// Đếm số tổng phần tử khi tìm kiếm phục vụ phân trang
    public long countTotalElements(String search) {
    return categoryRepository.countTotalElements(search);
    }
    //Tìm cate theo id
    public CategoryEntity findById(long id) {
    return categoryRepository.findById(id);
    }
    //Lưu và cập nhật
    public CategoryEntity save(CategoryEntity c) {
        return categoryRepository.save(c);
    }
    //Xóa theo id
    public boolean delete(Long id) {
    return categoryRepository.delete(id);
    }
}
