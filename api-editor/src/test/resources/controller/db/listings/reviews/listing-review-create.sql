DROP sequence IF EXISTS listing_reviews_id_sequence;
DROP TABLE IF EXISTS listing_reviews;
DROP SEQUENCE IF EXISTS users_id_sequence;
DROP TABLE IF EXISTS users;
DROP SEQUENCE IF EXISTS listings_id_sequence;
DROP TABLE IF EXISTS listings;

CREATE TABLE IF NOT EXISTS users (
   id bigint PRIMARY KEY,
   email_address varchar(256),
   hash_password varchar(256),
   first_name varchar(256),
   last_name varchar(256),
   language varchar(10),
   phone_number varchar(48),
   enabled boolean default true,
   deleted boolean default false
);


CREATE TABLE IF NOT EXISTS listings (
   id bigint PRIMARY KEY,
   email_address varchar(256)
);

CREATE TABLE IF NOT EXISTS listing_reviews(
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id) NOT NULL,
   parent_id bigint,
   author_id bigint references users(id) NOT NULL,
   message TEXT,
   rating int NOT NULL,
   user_local_date_time_creation timestamp without time zone,
   version bigint,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default NULL,
   deleted boolean default false,
   status varchar(20) NOT NULL
);
CREATE SEQUENCE listing_reviews_id_sequence START WITH 1 INCREMENT BY 1;