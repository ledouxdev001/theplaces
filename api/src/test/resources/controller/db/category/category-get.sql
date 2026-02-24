DROP TABLE IF EXISTS listing_descriptions;
DROP SEQUENCE IF EXISTS listing_descriptions_id_sequence;
DROP SEQUENCE IF EXISTS listings_id_sequence;
DROP TABLE IF EXISTS listing_categories;
DROP TABLE IF EXISTS listings;
DROP TABLE IF EXISTS category_descriptions;
DROP TABLE IF EXISTS categories;

CREATE TABLE IF NOT EXISTS categories (
    id bigint PRIMARY KEY,
    icon varchar(256),
    code varchar(256) UNIQUE,
    parent_id bigint,
    visible boolean default true,
    deleted boolean default false
);
CREATE SEQUENCE IF NOT EXISTS categories_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS category_descriptions (
    id bigint PRIMARY KEY,
    category_id bigserial references categories(id) NOT NULL,
    language varchar(12),
    title varchar(256),
    name varchar(256),
    url text,
    keywords text,
    description text
);
CREATE SEQUENCE IF NOT EXISTS category_descriptions_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listings (
    id bigserial PRIMARY KEY,
    creation_date timestamp without time zone default now(),
    last_modification_date timestamp without time zone default now()
);
CREATE SEQUENCE IF NOT EXISTS listings_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_categories (
    listing_id bigserial references listings(id) NOT NULL,
    category_id bigint references categories(id) NOT NULL
);
