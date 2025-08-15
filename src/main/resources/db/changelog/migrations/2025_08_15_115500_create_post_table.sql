--liquibase formatted sql

--changeset criteriaqueries:2025_08_15_115500_create_post_table dbms:postgresql
CREATE TABLE public.posts
(
    id         SERIAL PRIMARY KEY,
    title      VARCHAR(255),
    body       VARCHAR(255),
    user_id    BIGINT,
    created_at TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP,
    updated_by VARCHAR(255)
);

-- CREATE SEQUENCE posts_seq START 1;
-- SELECT setval('posts_seq', (SELECT MAX(id) FROM posts));
