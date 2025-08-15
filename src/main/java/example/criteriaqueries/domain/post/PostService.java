package example.criteriaqueries.domain.post;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostPort postPort;

    public List<Post> findAll() {
        return postPort.findAll();
    }

    public Optional<Post> findById(Long id) {
        return postPort.findById(id);
    }

    public Post create(Post post) {
        return postPort.save(post.withUserId(1L));
    }
}
