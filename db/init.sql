BEGIN;

DROP TABLE IF EXISTS books;
DROP TABLE IF EXISTS authors;

CREATE TABLE authors (
                         id           BIGSERIAL PRIMARY KEY,
                         name         VARCHAR(200) NOT NULL,
                         email        VARCHAR(200) UNIQUE,
                         created_at   TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE books (
                       id             BIGSERIAL PRIMARY KEY,
                       author_id      BIGINT NOT NULL REFERENCES authors(id) ON DELETE CASCADE,
                       title          VARCHAR(300) NOT NULL,
                       isbn           VARCHAR(32) UNIQUE,
                       published_year INT,
                       created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

INSERT INTO authors(name, email) VALUES
                                     ('Robert Martin', 'unclebob@example.com'),
                                     ('Martin Fowler', 'mfowler@example.com');

INSERT INTO books(author_id, title, isbn, published_year) VALUES
                                                              ((SELECT id FROM authors WHERE email='unclebob@example.com'), 'Clean Code', '978-0132350884', 2008),
                                                              ((SELECT id FROM authors WHERE email='mfowler@example.com'), 'Refactoring', '978-0201485677', 1999);

COMMIT;
