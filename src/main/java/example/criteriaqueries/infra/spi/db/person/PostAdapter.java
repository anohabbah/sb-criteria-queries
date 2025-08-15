package example.criteriaqueries.infra.spi.db.person;

import example.criteriaqueries.domain.post.Post;
import example.criteriaqueries.domain.post.PostPort;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PostAdapter implements PostPort {
    private final PostEntityRepository postEntityRepository;
    private final EntityManager em;
    private final PostEntityMapper postEntityMapper;

    @Override
    public List<Post> findAll() {
        CriteriaBuilder builder = em.getCriteriaBuilder();
        CriteriaQuery<PostEntity> criteria = builder.createQuery(PostEntity.class);
        criteria.from(PostEntity.class);
        return em.createQuery(criteria)
                .setFirstResult(0)
                .setMaxResults(1000)
                .getResultList().stream().map(postEntityMapper::toDomain).toList();
    }

    @Override
    public Optional<Post> findById(Long id) {
        return postEntityRepository.findById(id).map(postEntityMapper::toDomain);
    }

    @Override
    @Transactional
    public Post save(Post post) {
        return postEntityMapper.toDomain(
                postEntityRepository.save(postEntityMapper.toEntity(post))
        );
    }
}
