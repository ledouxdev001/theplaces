DROP TABLE IF EXISTS listing_categories;
DROP SEQUENCE IF EXISTS listings_id_sequence;
DROP TABLE IF EXISTS listings;
DROP TABLE IF EXISTS categories;
DROP SEQUENCE IF EXISTS users_id_sequence;
DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS users (
   id bigint PRIMARY KEY,
   email_address varchar(256)
);
CREATE SEQUENCE users_id_sequence START WITH 1 INCREMENT BY 1;


CREATE TABLE IF NOT EXISTS categories (
   id bigserial PRIMARY KEY,
   code varchar(256) UNIQUE,
   visible boolean default true
);


CREATE TABLE IF NOT EXISTS listings (
    id bigint PRIMARY KEY,
    email_address varchar(256) NOT NULL,
    user_id bigint NOT NULL references users(id),
    all_time_opened boolean default false,
    version bigserial,
    short_link TEXT,
    price numeric(8, 2),
    status varchar(20) NOT NULL,
    agreed boolean default false,
    user_creation_date timestamp without time zone,
    creation_date timestamp without time zone default now(),
    last_modification_date timestamp without time zone default now(),
    enabled boolean default true,
    deleted boolean default false
);
CREATE SEQUENCE listings_id_sequence START WITH 1 INCREMENT BY 1;


CREATE TABLE IF NOT EXISTS listing_categories (
    listing_id bigint references listings(id) NOT NULL,
    category_id bigint references categories(id) NOT NULL,
    default_category boolean default false
);
ALTER TABLE listing_categories ADD CONSTRAINT listing_categories_key PRIMARY KEY (listing_id, category_id);