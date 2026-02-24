DROP SEQUENCE IF EXISTS listing_descriptions_id_sequence;
DROP TABLE IF EXISTS listing_descriptions;
DROP SEQUENCE IF EXISTS listing_open_hours_id_sequence;
DROP TABLE IF EXISTS listing_open_hours;
DROP SEQUENCE IF EXISTS listing_socials_id_sequence;
DROP TABLE IF EXISTS listing_socials;
DROP SEQUENCE IF EXISTS listing_categories_id_sequence;
DROP TABLE IF EXISTS listing_categories;
DROP SEQUENCE IF EXISTS listing_locations_id_sequence;
DROP TABLE IF EXISTS listing_pricings;
DROP SEQUENCE IF EXISTS listing_pricings_id_sequence;
DROP TABLE IF EXISTS currencies;
DROP TABLE IF EXISTS listing_locations;
DROP SEQUENCE IF EXISTS listing_reviews_id_sequence;
DROP TABLE IF EXISTS listing_reviews;
DROP SEQUENCE IF EXISTS listing_images_id_sequence;
DROP TABLE IF EXISTS listing_images;
DROP SEQUENCE IF EXISTS listing_faqs_id_sequence;
DROP TABLE IF EXISTS listing_faqs;
DROP SEQUENCE IF EXISTS listing_features_id_sequence;
DROP TABLE IF EXISTS listing_features;
DROP SEQUENCE IF EXISTS listings_id_sequence;
DROP TABLE IF EXISTS listings;
DROP TABLE IF EXISTS features;
DROP TABLE IF EXISTS social_medias;
DROP SEQUENCE IF EXISTS users_id_sequence;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS cities;
DROP TABLE IF EXISTS states;
DROP TABLE IF EXISTS countries;


CREATE TABLE IF NOT EXISTS users (
   id bigint PRIMARY KEY,
   email_address varchar(256)
);
CREATE SEQUENCE users_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS categories (
   id bigint PRIMARY KEY,
   image text,
   icon varchar(256),
   code varchar(256) UNIQUE,
   parent_id bigint,
   visible boolean default true,
   deleted boolean default false,
   display_on_home_page boolean default false,
   home_page_color varchar(25)
);

CREATE TABLE IF NOT EXISTS category_descriptions (
   id bigint PRIMARY KEY,
   category_id bigint references categories(id) NOT NULL,
   language varchar(12),
   name varchar(256),
   description text
);

CREATE TABLE IF NOT EXISTS countries (
   id varchar(48) PRIMARY KEY,
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS states (
   id bigserial NOT NULL PRIMARY KEY,
   country_id varchar(48) references countries(id) NOT NULL,
   enabled boolean default true
);

CREATE TABLE IF NOT EXISTS cities (
	id bigserial NOT NULL PRIMARY KEY,
	state_id bigserial references states(id) NOT NULL,
	enabled boolean default true
);

CREATE TABLE IF NOT EXISTS features (
    id VARCHAR(30) PRIMARY KEY,
    visible boolean default true,
    deleted boolean default false
);

CREATE TABLE IF NOT EXISTS social_medias (
    id VARCHAR(20) PRIMARY KEY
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
   views bigint,
   user_creation_date timestamp without time zone,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default now(),
   publication_date timestamp without time zone,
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

CREATE TABLE IF NOT EXISTS listing_locations (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id) NOT NULL,
    country_id varchar(48) references countries(id) NOT NULL,
    state_id bigint references states(id) NOT NULL,
    city_id bigint references cities(id) NOT NULL,
    version bigserial,
    hidden boolean default false,
    default_location boolean default false,
    full_address TEXT,
    phone_number varchar(15),
    telephone varchar(15),
    email_address TEXT,
    website TEXT,
    creation_date timestamp without time zone default now(),
    last_modification_date timestamp without time zone default now(),
    deleted boolean default false
);
CREATE SEQUENCE listing_locations_id_sequence START WITH 1 INCREMENT BY 1;
ALTER TABLE listing_locations ADD CONSTRAINT listing_locations_listingId_countryId_stateId_cityId_Unique UNIQUE (listing_id, country_id, state_id, city_id);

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

CREATE TABLE IF NOT EXISTS listing_reviews (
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
   deleted boolean default false
);
CREATE SEQUENCE listing_reviews_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_images (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id),
    version bigserial,
    name varchar(256),
    original_name varchar(256),
    default_image boolean default false,
    image_url varchar(256),
    deleted boolean default false
);
CREATE SEQUENCE listing_images_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_open_hours (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id),
    version bigserial,
    opened_day varchar(15),
    closed boolean default false,
    opening_hour varchar(30),
    closing_hour varchar(30)
);
CREATE SEQUENCE listing_open_hours_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_socials (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id),
    social_media_id VARCHAR(25) references social_medias(id),
    version bigserial,
    url TEXT,
    deleted boolean default false
);
CREATE SEQUENCE listing_socials_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_features (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id) NOT NULL,
    feature_id VARCHAR(50) references features(id) NOT NULL
);
CREATE SEQUENCE listing_features_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_faqs (
    id bigint PRIMARY KEY,
    listing_id bigint references listings(id),
    version bigserial,
    question varchar(250),
    description TEXT,
    creation_date timestamp without time zone default now(),
    last_modification_date timestamp without time zone default now(),
    deleted boolean default false
);
CREATE SEQUENCE listing_faqs_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS currencies (
   id varchar(6) NOT NULL PRIMARY KEY,
   name varchar(256),
   code varchar(6) UNIQUE NOT NULL,
   symbol varchar(4) NOT NULL,
   iso varchar(6),
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS listing_pricings (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   min_price numeric(8, 2),
   max_price numeric(8, 2),
   type varchar(12),
   currency_id varchar(6) references currencies(id) NOT NULL
);
CREATE SEQUENCE listing_pricings_id_sequence START WITH 1 INCREMENT BY 1;
CREATE UNIQUE INDEX listing_pricings_name_idx ON listing_pricings(listing_id, type);
