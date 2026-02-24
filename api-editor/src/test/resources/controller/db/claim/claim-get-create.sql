DROP TABLE IF EXISTS listing_claims;
DROP TABLE IF EXISTS listing_locations;
DROP TABLE IF EXISTS listing_descriptions;
DROP TABLE IF EXISTS listings;
DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS users (
   id bigint PRIMARY KEY,
   first_name varchar(256),
   last_name varchar(256)
);

CREATE TABLE IF NOT EXISTS listings (
   id bigint PRIMARY KEY,
   user_id bigint
);

CREATE TABLE IF NOT EXISTS listing_descriptions (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id) NOT NULL,
   language varchar(12),
   name varchar(256)
);

CREATE TABLE IF NOT EXISTS listing_locations (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id) NOT NULL,
   country_id varchar(48),
   state_id bigint,
   city_id bigint,
   version bigint
);

CREATE TABLE IF NOT EXISTS listing_claims (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   author_id bigint references users(id),
   version bigserial,
   message text,
   status varchar(20),
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default now()
);