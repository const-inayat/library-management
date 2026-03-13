CREATE TABLE books
(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(150) NOT NULL,
    isbn VARCHAR(50) NOT NULL UNIQUE,
    total_copies INT NOT NULL,
    available_copies INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CHECK ( total_copies >= 0 ),
    CHECK ( available_copies >= 0 ),
    CHECK ( available_copies <= total_copies ),

    INDEX idx_books_title (title)
);

CREATE TABLE members
(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    membership_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP

);

CREATE TABLE book_loans
(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    book_id BIGINT NOT NULL,
    member_id BIGINT NOT NULL,
    borrow_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    due_date TIMESTAMP NOT NULL,
    returned_date TIMESTAMP NULL,
    status VARCHAR(50) NOT NULL,

    CONSTRAINT fk_loans_books
        FOREIGN KEY (book_id) REFERENCES books (id),

    CONSTRAINT fk_loans_members
        FOREIGN KEY (member_id) REFERENCES members (id),

    CHECK (returned_date IS NULL OR returned_date >= borrow_date),

    INDEX idx_loans_books (book_id),
    INDEX idx_loans_members (member_id),
    INDEX idx_loans_status (status),
    INDEX idx_loans_members_status (member_id, status)
);