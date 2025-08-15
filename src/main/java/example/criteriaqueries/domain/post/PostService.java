package example.criteriaqueries.domain.post;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostPort postPort;

    public List<Post> findAll() {
        return postPort.findAll();
    }
}
