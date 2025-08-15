package example.criteriaqueries.infra.api.rest.person;

import example.criteriaqueries.domain.post.Post;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
interface PostMapper {

    PostDto toDto(Post post);

    Post toDomain(CreatePostDto dto);
}
