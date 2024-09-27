package app.english_learning_app.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "otp")
public class OtpEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String code;
    @Column(name = "insertDate")
    private LocalDateTime insert_date;
    private Boolean status;
    private int retryCount = 0;
    @ManyToOne(fetch = FetchType.EAGER , cascade ={ CascadeType.PERSIST ,CascadeType.REMOVE ,CascadeType.MERGE})
    @JoinColumn(name = "user_id" ,referencedColumnName = "id")
    UserEntity userEntity;


}
