package vn.iotstar.entity;

import java.util.Set;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Users") // Tên bảng trong cơ sở dữ liệu là 'Users'
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") 
    private Long id; 

    @Column(name = "fullname")
    private String fullname;

    @Column(name = "email") 
    private String email;

    @Column(name = "password") 
    private String password;

    @Column(name = "phone") 
    private String phone;

    @ManyToMany
    @JoinTable(
        name = "user_category", // bảng liên kết 
        joinColumns = @JoinColumn(name = "user_id"), // Khóa ngoại cho User
        inverseJoinColumns = @JoinColumn(name = "category_id") // Khóa ngoại cho Category
    )
    private Set<Category> categories; // Quan hệ nhiều-nhiều với Category
}
