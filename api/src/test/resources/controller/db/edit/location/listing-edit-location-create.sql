
DROP SEQUENCE IF EXISTS listing_locations_id_sequence;
DROP TABLE IF EXISTS listing_locations;
DROP TABLE IF EXISTS cities;
DROP TABLE IF EXISTS states;
DROP TABLE IF EXISTS countries;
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
   short_link TEXT,
   version bigint,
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

CREATE TABLE IF NOT EXISTS countries (
   id varchar(48) PRIMARY KEY,
   name_fr varchar(255),
   name_en varchar(255),
   date_format varchar(15) DEFAULT 'yyyy/mm/dd',
   time_format INT default 24,
   time_zone_id varchar(32) default 'America/New_York',
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS states (
   id bigint NOT NULL PRIMARY KEY,
   country_id varchar(48) references countries(id) NOT NULL
);

CREATE TABLE IF NOT EXISTS cities (
   id bigint NOT NULL PRIMARY KEY,
   state_id bigint references states(id) NOT NULL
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
CREATE SEQUENCE listing_locations_id_sequence START WITH 1 INCREMENT BY 1;
ALTER TABLE listing_locations
ADD CONSTRAINT listing_locations_listingId_countryId_stateId_cityId_Unique
UNIQUE (listing_id, country_id, state_id, city_id);