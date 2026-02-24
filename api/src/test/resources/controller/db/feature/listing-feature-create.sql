DROP SEQUENCE IF EXISTS listing_features_id_sequence;
DROP TABLE IF EXISTS listing_features;
DROP TABLE IF EXISTS features;
DROP SEQUENCE IF EXISTS listings_id_sequence;
DROP TABLE IF EXISTS listings;
DROP SEQUENCE IF EXISTS users_id_sequence;
DROP TABLE IF EXISTS users;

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
   email_address varchar(256) NOT NULL,
   user_id bigint NOT NULL references users(id),
   all_time_opened boolean default false,
   version bigint,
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
CREATE TABLE IF NOT EXISTS features (
    id VARCHAR(50) PRIMARY KEY,
    icon  varchar(50),
    label_fr varchar(100) NOT NULL,
    label_en varchar(100) NOT NULL,
    visible boolean default true,
    deleted boolean default false
 );
CREATE TABLE IF NOT EXISTS listing_features (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id) NOT NULL,
    feature_id VARCHAR(50) references features(id) NOT NULL
 );
CREATE SEQUENCE listing_features_id_sequence START WITH 1 INCREMENT BY 1;