package example.criteriaqueries.infra.spi.db.person;

import example.criteriaqueries.domain.post.Post;
import org.mapstruct.Mapper;

@Mapper
interface PostEntityMapper {
    Post toDomain(PostEntity postEntity);

    PostEntity toEntity(Post post);
}
