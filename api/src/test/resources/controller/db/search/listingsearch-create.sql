DROP TABLE IF EXISTS listing_descriptions;
DROP SEQUENCE IF EXISTS listing_descriptions_id_sequence;
DROP TABLE IF EXISTS listings;
DROP SEQUENCE IF EXISTS listings_id_sequence;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS listing_categories;
DROP SEQUENCE IF EXISTS listing_categories_id_sequence;
DROP TABLE IF EXISTS countries;
DROP TABLE IF EXISTS listing_addresses;
DROP SEQUENCE IF EXISTS listing_addresses_id_sequence;


CREATE TABLE IF NOT EXISTS categories (
   id bigserial PRIMARY KEY,
   image text,
   icon varchar(256),
   code varchar(256) UNIQUE,
   parent_id varchar(48),
   visible boolean default true,
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS category_descriptions (
   id bigserial PRIMARY KEY,
   category_id bigserial references categories(id) NOT NULL,
   language varchar(12),
   title varchar(256),
   name varchar(256),
   url text,
   keywords text,
   description text
);

CREATE TABLE IF NOT EXISTS countries (
   id varchar(48) PRIMARY KEY,
   code varchar(17) NOT NULL,
   alpha_code2 varchar(2) NOT NULL,
   alpha_code3 varchar(3) NOT NULL,
   name_fr varchar(255),
   name_en varchar(255),
   dateFormat varchar(15) DEFAULT 'yyyy/mm/dd',
   timeFormat INT default 24,
   timezoneId varchar(32) default 'America/New_York',
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS states (
	id bigserial NOT NULL PRIMARY KEY,
	country_id varchar(48) references countries(id) NOT NULL,
	code varchar(5),
	name varchar(256),
   enabled boolean default true
);

CREATE TABLE IF NOT EXISTS cities (
	id bigserial  NOT NULL PRIMARY KEY,
	code varchar(5),
	name varchar(256),
	state_id bigserial  references states(id) NOT NULL,
	enabled boolean default true
);

CREATE TABLE IF NOT EXISTS listings (
   id bigserial PRIMARY KEY,
   email_address varchar(256) NOT NULL,
   all_time_opened boolean default false,
   version bigserial,
   short_link TEXT,
   price numeric(8, 2),
   status varchar(20) NOT NULL,
   country_id varchar(48)  references countries(id) NOT NULL,
   state_id bigserial references states(id) NOT NULL,
   city_id bigserial  references cities(id) NOT NULL,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default now(),
   enabled boolean default true,
   deleted boolean default false
);
CREATE SEQUENCE listings_id_sequence START WITH 2 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_descriptions (
    id bigserial PRIMARY KEY,
    listing_id bigserial references listings(id) NOT NULL,
    version bigserial,
    language varchar(12),
    title varchar(256),
    name varchar(256),
    tag_line varchar(256),
    description text,
    tags TEXT
);
CREATE SEQUENCE listing_descriptions_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_categories (
    listing_id bigserial references listings(id) NOT NULL,
    category_id bigint references categories(id) NOT NULL
);
CREATE SEQUENCE listing_categories_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_addresses (
    id bigserial PRIMARY KEY,
    listing_id bigserial references listings(id),
    version bigserial,
    full_address TEXT,
    phone_number varchar(15),
    country_id varchar(48) references countries(id),
    date_added timestamp without time zone default now()
);
CREATE SEQUENCE listing_addresses_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_images (
   id bigserial PRIMARY KEY,
   listing_id bigserial references listings(id),
   version bigserial,
   name varchar(256),
   original_name varchar(256),
   default_image boolean default false,
   image_url varchar(256),
   deleted boolean default false
   );
CREATE SEQUENCE listing_images_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS listing_open_hours (
    id bigserial PRIMARY KEY,
    listing_id bigserial references listings(id),
    version bigserial,
    days varchar(15),
    closed boolean default false,
    opening_hour varchar(30),
    closing_hour varchar(30)
);
CREATE SEQUENCE listing_open_hours_id_sequence START WITH 1 INCREMENT BY 1;