CREATE TABLE users
(
    id           UUID         NOT NULL,
    email        VARCHAR(255) NOT NULL,
    display_name VARCHAR(255) NOT NULL,
    created_at   TIMESTAMPTZ  NOT NULL,
    updated_at   TIMESTAMPTZ  NOT NULL,

    CONSTRAINT pk_users PRIMARY KEY (id)
);

CREATE UNIQUE INDEX ux_users_email_lower
    ON users (LOWER(TRIM(email)));


CREATE TABLE categories
(
    id         UUID         NOT NULL,
    name       VARCHAR(50)  NOT NULL,
    user_id    UUID         NOT NULL,
    created_at TIMESTAMPTZ  NOT NULL,
    updated_at TIMESTAMPTZ  NOT NULL,

    CONSTRAINT pk_categories PRIMARY KEY (id),

    CONSTRAINT fk_categories_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE,

    CONSTRAINT chk_categories_name_not_blank
        CHECK (LENGTH(TRIM(name)) > 0)
);

CREATE UNIQUE INDEX ux_categories_user_name
    ON categories (user_id, LOWER(TRIM(name)));