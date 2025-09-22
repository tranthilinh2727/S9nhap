package com.ra.session09.repository;

import com.ra.session09.Model.Entity.CategoryEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // Đánh dấu là tầng repository để Spring quản lý (bean DAO)
public class CategoryRepository {
    @Autowired
    private SessionFactory sessionFactory; // inject SessionFactory để thao tác với Hibernate

    // 📌 Lấy tất cả category, có phân trang và search
    public List<CategoryEntity> findAll(int offset, int limit, String searchName) {
        Session session = sessionFactory.openSession(); // mở session kết nối DB
        List<CategoryEntity> categories = session.createQuery(
                        "FROM CategoryEntity c WHERE (:search IS NULL OR c.cateName LIKE :search)", // HQL query
                        CategoryEntity.class)
                .setParameter("search", "%" + searchName + "%") // set giá trị cho biến :search
                .setFirstResult(offset)   // bản ghi bắt đầu (ví dụ: page 2 offset=limit*(page-1))
                .setMaxResults(limit)     // số bản ghi tối đa trả về (page size)
                .getResultList();
        session.close(); // đóng session
        return categories; // trả về danh sách
    }

    // 📌 Đếm tổng số phần tử (dùng cho phân trang)
    public long countTotalElements(String searchName) {
        Session session = sessionFactory.openSession();
        Long count = session.createQuery(
                        "SELECT COUNT(c) FROM CategoryEntity c WHERE (:search IS NULL OR c.cateName LIKE :search)",
                        Long.class)
                .setParameter("search", "%" + searchName + "%") // điều kiện tìm kiếm theo tên
                .uniqueResult(); // trả về duy nhất 1 kết quả (tổng số bản ghi)
        session.close();
        return count;
    }

    // 📌 Tìm category theo id
    public CategoryEntity findById(long id) {
        Session session = sessionFactory.openSession();
        CategoryEntity c = session.get(CategoryEntity.class, id); // get 1 entity theo id
        session.close();
        return c;
    }

    // 📌 Lưu hoặc cập nhật category
    public CategoryEntity save(CategoryEntity c) {
        Transaction transaction = null;
        try {
            Session session = sessionFactory.openSession();
            transaction = session.beginTransaction(); // bắt đầu transaction
            session.saveOrUpdate(c); // nếu id tồn tại → update, nếu chưa → insert
            transaction.commit(); // commit transaction nếu không lỗi
            session.close();
            return c;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback(); // rollback nếu có lỗi
            return null;
        }
    }

    // 📌 Xóa category theo id
    public boolean delete(Long id) {
        Transaction transaction = null;
        try {
            Session session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            CategoryEntity cat = session.get(CategoryEntity.class, id); // tìm category theo id
            if (cat != null) {
                session.delete(cat); // xóa entity
                transaction.commit(); // commit transaction
                session.close();
                return true;
            }
            session.close();
            return false; // nếu không tìm thấy thì trả về false
        } catch (Exception e) {
            if (transaction != null) transaction.rollback(); // rollback nếu có lỗi
            return false;
        }
    }
}
