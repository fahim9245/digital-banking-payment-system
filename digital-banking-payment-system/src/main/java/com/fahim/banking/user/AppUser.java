package com.fahim.banking.user;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="app_users") public class AppUser {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(name="full_name",nullable=false) private String fullName;
@Column(nullable=false,unique=true) private String email;
@Column(name="password_hash",nullable=false) private String passwordHash;
@Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
@Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
protected AppUser(){} public AppUser(String n,String e,String p,Role r){fullName=n;email=e;passwordHash=p;role=r;}
public Long getId(){return id;} public String getFullName(){return fullName;} public String getEmail(){return email;} public String getPasswordHash(){return passwordHash;} public Role getRole(){return role;}
}