package com.springboot.eainlink.customer.model;

import com.springboot.eainlink.user.model.Account;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "customer_profile")
public class CustomerProfile {

    @Id
    @UuidGenerator
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "account_id",
            nullable = false,
            unique = true,
            foreignKey = @ForeignKey(name = "fk_customer_profile_account")
    )
    private Account account;

    @Column(name = "name")
    private String name;

    @Column(name = "profile_image")
    private String profileImage;
}