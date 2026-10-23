-- V25__create_kids_birthday_leads.sql
-- Лиды с детских SEO-страниц/лендинга (детский день рождения), отдельно от заказов пиццы

CREATE TABLE kids_birthday_leads (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    phone VARCHAR(32) NOT NULL,
    city VARCHAR(100),
    quiz_age VARCHAR(50),
    source_page VARCHAR(255),
    comment TEXT,
    notified BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_kids_birthday_leads_created_at ON kids_birthday_leads (created_at);
CREATE INDEX idx_kids_birthday_leads_phone ON kids_birthday_leads (phone);
