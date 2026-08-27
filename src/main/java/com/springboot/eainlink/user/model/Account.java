package com.springboot.eainlink.user.model;

import com.springboot.eainlink.common.code.CommonState;
import com.springboot.eainlink.common.code.account.UserAccountRole;
import com.springboot.eainlink.common.model.EntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(
        name = "account",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_user_account_role",
                        columnNames = {"user_id", "user_account_role"}
                )
        }
)
public class Account extends EntityBase {

    @Id
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_account_user"
            )
    )
    private User user;

    @Column(name = "user_account_role", nullable = false, length = 20)
    private UserAccountRole userAccountRole;

    @Column(name = "status", nullable = false, length = 20)
    private CommonState status;

    public void delete() {
        this.status = CommonState.DELETED;
    }
}