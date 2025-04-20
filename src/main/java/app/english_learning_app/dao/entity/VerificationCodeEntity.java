package app.english_learning_app.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "verification_code")
public class VerificationCodeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String email;
    private String mobile;
    private String code;

    @Column(name = "creation_date")
    private Date createDate;

    private int duration = 60;

    @ManyToOne(fetch = FetchType.EAGER , cascade ={ CascadeType.PERSIST ,CascadeType.REMOVE ,CascadeType.MERGE })
    @JoinColumn(name = "user_id" ,referencedColumnName = "id")
    UserEntity userEntity;


}
