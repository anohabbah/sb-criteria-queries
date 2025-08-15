--liquibase formatted sql

--changeset criteriaqueries:2025_08_15_120800_insert_dummy_posts dbms:postgresql splitStatements:false
DO $$
DECLARE
    i integer := 1;
BEGIN
    WHILE i <= 100 LOOP
        INSERT INTO posts (id, title, body, user_id, created_at, created_by, updated_at, updated_by) VALUES (
            i,
            'Lorem ipsum dolor sit amet, consectetur adipisicing elit. ' || i,
            'Sed quaerat accusantium dolores. Velit illum fuga voluptas. Dolore atque rerum totam ut. Accusantium earum enim illum ad. Quis tempore nihil veritatis sed dolorem. Rerum quo explicabo nobis illo.',
            1,
            NOW(),
            pg_catalog.system_user(),
            NOW(),
            pg_catalog.system_user()
        );
        i := i + 1;
    END LOOP;
END $$;

SELECT setval('posts_id_seq', (SELECT MAX(id) FROM posts));
