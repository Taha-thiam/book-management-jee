package sn.iage.isi.bookmanagmentjee.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import sn.iage.isi.bookmanagmentjee.utils.SessionContext;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    @CreationTimestamp
    @Column(updatable = false, name = "created_at", nullable = false)
    protected LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    protected LocalDateTime updatedAt;

    @Column(name = "user_created", nullable = false, updatable = false, length = 100)
    protected String userCreated;

    @Column(name = "user_updated", nullable = false, length = 100)
    protected String userUpdated;

    @PrePersist
    protected void onCreate() {
        String user = SessionContext.getCurrentUsername();
        this.userCreated = user;
        this.userUpdated = user;
    }

    @PreUpdate
    protected void onUpdate() {
        this.userUpdated = SessionContext.getCurrentUsername();
    }
}