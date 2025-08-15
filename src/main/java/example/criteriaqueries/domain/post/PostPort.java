package example.criteriaqueries.domain.post;

import java.util.List;
import java.util.Optional;

public interface PostPort {
    List<Post> findAll();

    Optional<Post> findById(Long id);

    Post save(Post post);
}
