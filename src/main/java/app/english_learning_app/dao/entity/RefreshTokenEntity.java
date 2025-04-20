//package app.english_learning_app.dao.entity;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.time.ZonedDateTime;
//import java.util.UUID;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//@Entity
//@Table(name = "refresh_token")
//public class RefreshTokenEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    @Builder.Default
//    private  String uuid = UUID.randomUUID().toString();
//
//    @Column
//    private String token;
//    @Column
//    private ZonedDateTime expiration;
//
//    @OneToOne
//    @JoinColumn(nullable = false,name = "user_id")
//    private UserEntity user;
//}
