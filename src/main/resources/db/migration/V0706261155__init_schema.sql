CREATE TABLE IF NOT EXISTS user_profile (
    user_id UUID NOT NULL UNIQUE DEFAULT gen_random_uuid(),
    email VARCHAR(100) NOT NULL UNIQUE,
    first_name VARCHAR(100) DEFAULT NULL,
    last_name VARCHAR(100) DEFAULT NULL,
    phone VARCHAR(12) UNIQUE DEFAULT NULL,
    date_of_birth DATE DEFAULT NULL,
    country VARCHAR(40) DEFAULT NULL,
    citizenship VARCHAR(40) DEFAULT NULL,

    accept_status VARCHAR(40) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT NULL,

    CONSTRAINT pk_user_profile PRIMARY KEY (user_id),

    CONSTRAINT check_email_valid CHECK ( email ~ '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$' ),
    CONSTRAINT check_phone_valid CHECK (phone ~ '^[0-9]{12}$'),

    CONSTRAINT check_first_name_capitalized CHECK (first_name IS NULL OR first_name ~ '^[A-ZА-ЯЁ][a-zа-яё]*$'),
    CONSTRAINT check_last_name_capitalized CHECK (last_name IS NULL OR last_name ~ '^[A-ZА-ЯЁ][a-zа-яё]*$')
);

CREATE INDEX idx_user_profile_email ON user_profile (email);
CREATE INDEX idx_user_profile_phone ON user_profile (phone);



