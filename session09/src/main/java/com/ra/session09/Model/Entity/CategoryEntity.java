package com.ra.session09.Model.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity //Đánh dấu Entity Hibernate quản lý
@AllArgsConstructor//tự sinh contructor có tham số
@NoArgsConstructor //Tự sinh contructor ko tham số
@Data //tự sinh get,set,tostring
@Builder // hỗ trợ builder partern
@Table(name="categories") //set tên bảng trong data base
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Cho id là khóa chính , tự tưng
    @Column(name="cate_id")
    private long cateId;
    @Column (name = "cate_name", nullable = false,unique = true,length = 100)
    private String cateName;
    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "status")
    private Boolean status;
}
//Các thuộc tính trong @Colum
//name → tên cột trong DB (mặc định = tên field).
//nullable → cho phép null (false = NOT NULL).
//unique → giá trị duy nhất.
//length → độ dài chuỗi (mặc định 255).
//columnDefinition → tự set kiểu SQL (vd: TEXT, DATE...).
//insertable → có cho phép insert hay không.
//updatable → có cho phép update hay không.
//precision → tổng số chữ số cho kiểu số thập phân.
//scale → số chữ số sau dấu phẩy.