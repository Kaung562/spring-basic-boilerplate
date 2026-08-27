package com.springboot.eainlink.user.model;

import com.springboot.eainlink.common.code.CommonState;
import com.springboot.eainlink.common.model.EntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@Entity
@NoArgsConstructor
@SQLRestriction("status <> 0")
@Table(
        name = "\"user\"",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_user_phone_number",
                        columnNames = "phone_number"
                )
        }
)
public class User extends EntityBase {

    @Id
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column
    private String password;

    @Column
    private String email;

    @Column
    private String phoneNumber;

    @Column(unique = true)
    private String userName;

    @Column
    private CommonState status;

    public void delete() {
        this.status = CommonState.DELETED;
    }
}
