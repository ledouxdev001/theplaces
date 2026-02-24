CREATE TABLE IF NOT EXISTS countries (
			id varchar(17) PRIMARY KEY,
			code varchar(17) NOT NULL,
			flag varchar(32) ,
			alpha_code2 varchar(2) NOT NULL,
			alpha_code3 varchar(3) NOT NULL,
			name_fr varchar(255),
			name_en varchar(255),
			date_format varchar(15) DEFAULT 'yyyy/mm/dd',
			time_format INT default 24,
			time_zone_id varchar(32) default 'America/New_York',
			deleted boolean default false
			);
DROP SEQUENCE IF EXISTS states_id_sequence;
CREATE TABLE IF NOT EXISTS states (
    id Long NOT NULL PRIMARY KEY,
    country_id varchar(17) references countries(id) NOT NULL,
    code varchar(5),
    enabled boolean default true
   		  );
CREATE SEQUENCE states_id_sequence START WITH 1 INCREMENT BY 1;
DROP TABLE IF EXISTS state_descriptions;
DROP SEQUENCE IF EXISTS statede_scriptions_id_sequence;
CREATE TABLE IF NOT EXISTS state_descriptions (
    id bigserial PRIMARY KEY,
    state_id bigserial references states(id) NOT NULL,
    language varchar(12),
    name varchar(256),
    title varchar(100),
    description text,
    url varchar(100) default NULL
);
CREATE SEQUENCE state_descriptions_id_sequence START WITH 1 INCREMENT BY 1;
DROP SEQUENCE IF EXISTS cities_id_sequence;
CREATE TABLE IF NOT EXISTS cities (
 id Long NOT NULL PRIMARY KEY,
   state_id bigserial references states(id) NOT NULL,
   code varchar(5),
   enabled boolean default true
);
DROP TABLE IF EXISTS city_descriptions;
DROP SEQUENCE IF EXISTS city_descriptions_id_sequence;
CREATE TABLE IF NOT EXISTS city_descriptions (
   id bigserial PRIMARY KEY,
   city_id bigserial references cities(id) NOT NULL,
   language varchar(12),
   name varchar(256),
   title varchar(100),
   description text,
   url varchar(100) default NULL
);
CREATE SEQUENCE city_descriptions_id_sequence START WITH 1 INCREMENT BY 1;
CREATE TABLE IF NOT EXISTS listings (
   id bigserial PRIMARY KEY,
   email_address varchar(256) NOT NULL,
   all_time_opened boolean default false,
   version bigserial,
   short_link TEXT,
   price numeric(8, 2),
   status varchar(20) NOT NULL,
   country_id varchar(48) references countries(id) NOT NULL,
   state_id varchar(48) references states(id) NOT NULL,
   city_id varchar(48) references cities(id) NOT NULL,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default now(),
   enabled boolean default true,
   deleted boolean default false
);
CREATE SEQUENCE listings_id_sequence START WITH 1 INCREMENT BY 1;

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
