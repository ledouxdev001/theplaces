DROP SEQUENCE IF EXISTS listing_abuses_id_sequence;
DROP TABLE IF EXISTS listing_abuses;
DROP SEQUENCE IF EXISTS listings_id_sequence;
DROP TABLE IF EXISTS listings;

DROP SEQUENCE IF EXISTS users_id_sequence;
DROP TABLE IF EXISTS users;


CREATE TABLE IF NOT EXISTS users (
   id bigint PRIMARY KEY
);
CREATE SEQUENCE users_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listings (
    id bigint PRIMARY KEY
);
CREATE SEQUENCE listings_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_abuses (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id),
    author_id bigint references users(id),
    version bigserial,
    message text,
    status varchar(20),
    creation_date timestamp without time zone default now(),
    last_modification_date timestamp without time zone default now()
);
CREATE SEQUENCE listing_abuses_id_sequence START WITH 1 INCREMENT BY 1;
