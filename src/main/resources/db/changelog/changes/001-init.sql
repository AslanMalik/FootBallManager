--liquibase formatted sql

--changeset football-manager:001-create-clubs
CREATE TABLE IF NOT EXISTS clubs (
    id           BIGSERIAL PRIMARY KEY,
    name         VARCHAR(255) NOT NULL,
    city         VARCHAR(255),
    country      VARCHAR(255),
    founded_year INT,
    logo_url     VARCHAR(500)
);
--rollback DROP TABLE clubs;

--changeset football-manager:001-create-players
CREATE TABLE IF NOT EXISTS players (
    id           BIGSERIAL PRIMARY KEY,
    first_name   VARCHAR(255) NOT NULL,
    last_name    VARCHAR(255) NOT NULL,
    position     VARCHAR(100),
    age          INT,
    nationality  VARCHAR(255),
    market_value DOUBLE PRECISION,
    club_id      BIGINT REFERENCES clubs (id) ON DELETE SET NULL
);
--rollback DROP TABLE players;

--changeset football-manager:001-create-matches
CREATE TABLE IF NOT EXISTS matches (
    id           BIGSERIAL PRIMARY KEY,
    home_club_id BIGINT REFERENCES clubs (id) ON DELETE SET NULL,
    away_club_id BIGINT REFERENCES clubs (id) ON DELETE SET NULL,
    home_score   INT,
    away_score   INT,
    match_date   DATE,
    stadium      VARCHAR(255)
);
--rollback DROP TABLE matches;

--changeset football-manager:001-create-transfers
CREATE TABLE IF NOT EXISTS transfers (
    id            BIGSERIAL PRIMARY KEY,
    player_id     BIGINT REFERENCES players (id) ON DELETE SET NULL,
    from_club_id  BIGINT REFERENCES clubs (id) ON DELETE SET NULL,
    to_club_id    BIGINT REFERENCES clubs (id) ON DELETE SET NULL,
    fee           DOUBLE PRECISION,
    transfer_date DATE
);
--rollback DROP TABLE transfers;
