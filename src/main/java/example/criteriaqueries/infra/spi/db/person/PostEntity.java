package example.criteriaqueries.infra.spi.db.person;

import example.criteriaqueries.infra.config.ApplicationContextProvider;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.hibernate.proxy.HibernateProxy;
import org.springframework.data.domain.Auditable;
import org.springframework.lang.NonNull;

import java.time.Instant;
import java.util.Objects;
import java.util.Optional;

@Getter
@Setter
@ToString
@RequiredArgsConstructor
@SuperBuilder
@Entity
@Table(name = "posts")
class PostEntity implements Auditable<String, Long, Instant> {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO, generator = "posts_id_seq")
    @SequenceGenerator(name = "posts_id_seq", sequenceName = "posts_id_seq", allocationSize = 1)
    private Long id;
    private String title;
    private String body;
    private Long userId;

    // auditing
//    @Getter(AccessLevel.NONE)
//    @Setter(AccessLevel.NONE)
    private Instant createdAt;
    private String createdBy;
    private Instant updatedAt;
    private String updatedBy;

    @Override
    @NonNull
    public Optional<String> getCreatedBy() {
        return Optional.of(createdBy);
    }

    @Override
    public void setCreatedBy(@NonNull String createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    @NonNull
    public Optional<Instant> getCreatedDate() {
        return Optional.of(createdAt);
    }

    @Override
    public void setCreatedDate(@NonNull Instant creationDate) {
        this.createdAt = creationDate;
    }

    @Override
    @NonNull
    public Optional<String> getLastModifiedBy() {
        return Optional.of(updatedBy);
    }

    @Override
    public void setLastModifiedBy(@NonNull String lastModifiedBy) {
        this.updatedBy = lastModifiedBy;
    }

    @Override
    @NonNull
    public Optional<Instant> getLastModifiedDate() {
        return Optional.of(updatedAt);
    }

    @Override
    public void setLastModifiedDate(@NonNull Instant lastModifiedDate) {
        this.updatedAt = lastModifiedDate;
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        if (Objects.isNull(id)) return true;
        return !ApplicationContextProvider.getApplicationContext().getBean(PostEntityRepository.class).existsById(id);
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        PostEntity that = (PostEntity) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
