-- 1. Create users FIRST
CREATE TABLE IF NOT EXISTS public.users (
    id BIGINT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- 2. Then create addresses
CREATE TABLE IF NOT EXISTS public.addresses (
    id BIGINT PRIMARY KEY,
    street VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    zip VARCHAR(255) NOT NULL,
    user_id BIGINT NOT NULL,
    CONSTRAINT addresses_fk FOREIGN KEY (user_id)
        REFERENCES public.users (id)
);