package example.criteriaqueries.infra.api.rest.person;

import example.criteriaqueries.domain.post.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
class PersonController {
    private final PostService postService;
    private final PostMapper postMapper;

    @GetMapping
    List<PostDto> findAll() {
        return postService.findAll().stream().map(postMapper::toDto).toList();
    }
}
