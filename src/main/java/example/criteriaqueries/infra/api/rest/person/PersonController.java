package example.criteriaqueries.infra.api.rest.person;

import example.criteriaqueries.domain.post.Post;
import example.criteriaqueries.domain.post.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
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

    @GetMapping("/{id}")
    ResponseEntity<PostDto> findById(@PathVariable Long id) {
        return ResponseEntity.of(
                postService.findById(id)
                        .map(postMapper::toDto)
        );
    }

    @PostMapping
    ResponseEntity<PostDto> save(@RequestBody CreatePostDto postDto) {
        Post post = postService.create(postMapper.toDomain(postDto));
        return ResponseEntity.created(
                URI.create("/posts/" + post.id())
        ).body(
                postMapper.toDto(post)
        );
    }
}
