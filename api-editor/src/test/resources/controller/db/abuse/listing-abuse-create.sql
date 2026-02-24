DROP TABLE IF EXISTS listing_abuses;
DROP TABLE IF EXISTS listing_socials;
DROP TABLE IF EXISTS listing_features;
DROP TABLE IF EXISTS listing_open_hours;
DROP TABLE IF EXISTS listing_locations;
DROP TABLE IF EXISTS listing_categories;
DROP SEQUENCE IF EXISTS  listing_faq_descriptions_id_sequence;
DROP TABLE IF EXISTS listing_faq_descriptions;
DROP SEQUENCE IF EXISTS  listing_faqs_id_sequence;
DROP TABLE IF EXISTS listing_faqs;
DROP TABLE IF EXISTS listing_pricings;
DROP TABLE IF EXISTS listing_favourites;
DROP TABLE IF EXISTS listing_badges;
DROP TABLE IF EXISTS listing_ratings;
DROP TABLE IF EXISTS listing_reviews;
DROP TABLE IF EXISTS listing_images;
DROP TABLE IF EXISTS listing_descriptions;
DROP TABLE IF EXISTS user_localizations;
DROP TABLE IF EXISTS city_descriptions;
DROP TABLE IF EXISTS cities;
DROP TABLE IF EXISTS state_descriptions;
DROP TABLE IF EXISTS states;
DROP SEQUENCE IF EXISTS category_descriptions_id_sequence;
DROP TABLE IF EXISTS category_descriptions;
DROP SEQUENCE IF EXISTS categories_id_sequence;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS features;
DROP TABLE IF EXISTS social_medias;
DROP TABLE IF EXISTS countries;
DROP TABLE IF EXISTS currencies;
DROP TABLE IF EXISTS listings;
DROP SEQUENCE IF EXISTS users_id_sequence;
DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS currencies (
   id varchar(6) NOT NULL PRIMARY KEY,
   name varchar(256),
   code varchar(6) UNIQUE NOT NULL,
   symbol varchar(4) NOT NULL,
   iso varchar(6),
   deleted boolean default false
);
CREATE TABLE IF NOT EXISTS features (
   id VARCHAR(50) PRIMARY KEY,
   icon  varchar(50),
   label_fr varchar(100) NOT NULL,
   label_en varchar(100) NOT NULL,
   visible boolean default true,
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS social_medias (
   id VARCHAR(20) PRIMARY KEY,
   type  varchar(25),
   icon varchar(100) NOT NULL,
   visible boolean default true
);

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
CREATE SEQUENCE categories_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS category_descriptions (
   id bigint PRIMARY KEY,
   category_id bigint references categories(id) NOT NULL,
   language varchar(12),
   name varchar(256),
   description text
);
CREATE SEQUENCE category_descriptions_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS countries (
   id varchar(48) PRIMARY KEY,
   code varchar(17) NOT NULL,
   flag varchar(32),
   alpha_code2 varchar(2) NOT NULL,
   alpha_code3 varchar(3) NOT NULL,
   name_fr varchar(255),
   name_en varchar(255),
   date_format varchar(15) DEFAULT 'yyyy/mm/dd',
   time_format INT default 24,
   time_zone_id varchar(32) default 'America/New_York',
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS states (
   id bigint NOT NULL PRIMARY KEY,
   country_id varchar(48) references countries(id) NOT NULL,
   code varchar(5),
   enabled boolean default true
);

CREATE TABLE IF NOT EXISTS state_descriptions (
   id bigint PRIMARY KEY,
   state_id bigint references states(id) NOT NULL,
   language varchar(12),
   name varchar(256),
   title varchar(100),
   description text
);

CREATE TABLE IF NOT EXISTS cities (
   id bigint NOT NULL PRIMARY KEY,
   code varchar(5),
   name varchar(256),
   image text,
   state_id bigint references states(id) NOT NULL,
   enabled boolean default true
);

CREATE TABLE IF NOT EXISTS city_descriptions (
   id bigint PRIMARY KEY,
   city_id bigint references cities(id) NOT NULL,
   language varchar(12),
   name varchar(256),
   title varchar(100),
   description text
);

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
CREATE SEQUENCE users_id_sequence START WITH 4 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS user_localizations (
   user_id bigint references users(id) NOT NULL,
   country_id varchar(48) references countries(id) NOT NULL,
   state_id bigint references states(id) NOT NULL,
   city_id bigint references cities(id) NOT NULL
);
ALTER TABLE user_localizations ADD CONSTRAINT user_localizations_key PRIMARY KEY (user_id, country_id, state_id, city_id);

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
   enabled boolean default true,
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS listing_categories (
   listing_id bigint references listings(id) NOT NULL,
   category_id bigint references categories(id) NOT NULL,
   default_category boolean default false
);
ALTER TABLE listing_categories ADD CONSTRAINT listing_categories_key PRIMARY KEY (listing_id, category_id);

CREATE TABLE IF NOT EXISTS listing_descriptions (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id) NOT NULL,
   version bigint,
   language varchar(12),
   tag_line varchar(256),
   tags TEXT,
   name varchar(256),
   description text
);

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

CREATE TABLE IF NOT EXISTS listing_images (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   version bigint,
   client_id varchar(256),
   original_name varchar(256),
   extension varchar(5),
   mime_type varchar(256),
   default_image boolean default false,
   deleted boolean default false,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default NULL
);

CREATE TABLE listing_favourites(
   user_id bigint references users(id) NOT NULL,
   listing_id bigint references listings(id) NOT NULL
);
ALTER TABLE listing_favourites ADD CONSTRAINT listing_favourites_key PRIMARY KEY (user_id, listing_id);

CREATE TABLE IF NOT EXISTS listing_ratings (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   rating numeric(8, 2),
   version bigint,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default now()
);

CREATE TABLE IF NOT EXISTS listing_badges (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   review_count bigint,
   favourites bigint,
   featured boolean default false
);

CREATE TABLE IF NOT EXISTS listing_pricings (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   min_price numeric(8, 2),
   max_price numeric(8, 2),
   type varchar(12),
   currency_id varchar(6) references currencies(id) NOT NULL
);

CREATE TABLE IF NOT EXISTS listing_faqs (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   version bigserial,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default now(),
   deleted boolean default false
);
CREATE SEQUENCE listing_faqs_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_faq_descriptions (
   id bigint PRIMARY KEY,
   faq_id bigint references listing_faqs(id) NOT NULL,
   version bigint,
   language varchar(12),
   name varchar(256),
   description text
);
CREATE SEQUENCE listing_faq_descriptions_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_categories (
   listing_id bigint references listings(id) NOT NULL,
   category_id bigint references categories(id) NOT NULL,
   default_category boolean default false
);

CREATE TABLE IF NOT EXISTS listing_locations (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id) NOT NULL,
   country_id varchar(48) references countries(id) NOT NULL,
   state_id bigint references states(id) NOT NULL,
   city_id bigint references cities(id) NOT NULL,
   version bigint,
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

CREATE TABLE IF NOT EXISTS listing_open_hours (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   version bigint,
   opened_day varchar(15),
   closed boolean default false,
   opening_hour varchar(30),
   closing_hour varchar(30)
);

CREATE TABLE IF NOT EXISTS listing_features (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id) NOT NULL,
   feature_id VARCHAR(50) references features(id) NOT NULL
);

CREATE TABLE IF NOT EXISTS listing_socials (
   id bigint PRIMARY KEY,
   listing_id bigint references listings(id),
   social_media_id VARCHAR(25) references social_medias(id),
   version bigint,
   url TEXT,
   deleted boolean default false
);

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