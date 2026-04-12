-- Create the tags table
CREATE TABLE IF NOT EXISTS public.tags (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

-- Create the user_tags join table
CREATE TABLE IF NOT EXISTS public.user_tags (
    user_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,

    PRIMARY KEY (user_id, tag_id),

    CONSTRAINT fk_user
        FOREIGN KEY (user_id)
        REFERENCES public.users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_tag
        FOREIGN KEY (tag_id)
        REFERENCES public.tags(id)
        ON DELETE CASCADE
);