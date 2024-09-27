package app.english_learning_app.dao.entity;


import app.english_learning_app.model.enumclasses.UserRole;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class UserEntity implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "user_name")
    private String username;
    @Column(name = "password")
    @JsonIgnore
    private String password;
    @Column(name = "full_name")
    private String fullName;
    private String email;
    @Column(name = "token")
    private String token;
    @Column(name = "phone")
    private String phone;
    @Column(name = "is_active")
    private boolean isActive;

    @Column(name = "device_id")
    private String deviceId;

    @JsonIgnore
    private String pin;

    @JsonIgnore
    private Boolean isFirstTimeRegister;

    private boolean userIsProOrNot;
    @Enumerated(EnumType.STRING)
    private UserRole role;



    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @JsonIgnore
    @Override
    public  boolean isAccountNonExpired(){
        return false;
    }

    @JsonIgnore
    @Override
    public boolean isAccountNonLocked(){
        return false;
    }
    @JsonIgnore
    @Override
    public boolean isCredentialsNonExpired(){
        return false;
    }
    @JsonIgnore
    @Override
    public boolean isEnabled(){
        return false;
    }
}

