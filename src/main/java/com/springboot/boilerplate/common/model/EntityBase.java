package com.springboot.boilerplate.common.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@MappedSuperclass
@Getter
public abstract class EntityBase {

    @Version
    protected Integer version;

    @CreationTimestamp
    @Column(
            name = "ctime",
            insertable = true,
            updatable = false
    )
    protected Instant cTime;

    @UpdateTimestamp
    @Column(
            name = "utime",
            insertable = true,
            updatable = true
    )
    protected Instant uTime;

    @JsonIgnore
    public boolean isFresh() {
        return version == null;
    }
}
