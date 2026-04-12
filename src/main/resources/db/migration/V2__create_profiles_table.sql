CREATE TABLE IF NOT EXISTS public.profiles (
    id BIGINT PRIMARY KEY,
    bio TEXT,
    phone_number VARCHAR(20),
    date_of_birth DATE,
    loyalty_points INTEGER DEFAULT 0,

    CONSTRAINT profiles_user_fk
        FOREIGN KEY (id)
        REFERENCES public.users(id)
        ON DELETE CASCADE
);