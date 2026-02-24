DROP INDEX IF EXISTS listing_descriptions_name_idx;
DROP INDEX IF EXISTS listing_descriptions_tags_idx;
DROP TABLE IF EXISTS listing_descriptions;
DROP SEQUENCE IF EXISTS listing_descriptions_id_sequence;
DROP SEQUENCE IF EXISTS listings_id_sequence;
DROP TABLE IF EXISTS listings;
DROP SEQUENCE IF EXISTS users_id_sequence;
DROP TABLE IF EXISTS users;


CREATE TABLE IF NOT EXISTS users (
   id bigint PRIMARY KEY,
   email_address varchar(256)
);
CREATE SEQUENCE users_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listings (
    id bigint PRIMARY KEY,
    email_address varchar(256) NOT NULL,
    user_id bigint NOT NULL references users(id),
    all_time_opened boolean default false,
    version bigserial,
    short_link TEXT,
    price numeric(8, 2),
    agreed boolean default false,
    status varchar(20) NOT NULL,
    user_creation_date timestamp without time zone,
    creation_date timestamp without time zone default now(),
    last_modification_date timestamp without time zone default now(),
    enabled boolean default true,
    deleted boolean default false
);
CREATE SEQUENCE listings_id_sequence START WITH 1 INCREMENT BY 1;


CREATE TABLE IF NOT EXISTS listing_descriptions (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id) NOT NULL,
    version bigserial,
    language varchar(12),
    tag_line varchar(256),
    tags TEXT,
    name varchar(256),
    description text
);
CREATE SEQUENCE listing_descriptions_id_sequence START WITH 1 INCREMENT BY 1;
CREATE UNIQUE INDEX listing_descriptions_name_idx ON listing_descriptions(language, name);
CREATE UNIQUE INDEX listing_descriptions_tags_idx ON listing_descriptions(language, tags);