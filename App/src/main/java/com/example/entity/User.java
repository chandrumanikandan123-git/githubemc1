package com.example.entity;

import java.util.HashSet;
import java.util.Set;
import com.example.entity.Status;  
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.entity.Role; 

@Entity 
@Table(name = "users")
@Getter
@Setter 
@NoArgsConstructor 
@AllArgsConstructor
public class User {
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column(nullable=false, unique=true) private String username;
@Column(nullable=false, unique=true) private String email;
@Column(nullable=false) private String passwordHash;
@Enumerated(EnumType.STRING)
private Status status = Status.ACTIVE;
@ManyToMany(fetch = FetchType.EAGER)
@JoinTable(
    name="user_roles",
    joinColumns=@JoinColumn(name="user_id"),
    inverseJoinColumns=@JoinColumn(name="role_id")
)
private Set<Role> roles = new HashSet<>();


}