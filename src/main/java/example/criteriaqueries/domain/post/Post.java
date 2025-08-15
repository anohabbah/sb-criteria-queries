package example.criteriaqueries.domain.post;

import lombok.With;

@With
public record Post(Long id, String title, String body, Long userId) {
}
