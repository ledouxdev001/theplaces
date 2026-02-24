
DROP TABLE IF EXISTS city_descriptions;
DROP TABLE IF EXISTS cities;
DROP TABLE IF EXISTS state_descriptions;
DROP TABLE IF EXISTS states;
DROP TABLE IF EXISTS countries;
DROP TABLE IF EXISTS currencies;


CREATE TABLE IF NOT EXISTS currencies (
   id varchar(6) NOT NULL PRIMARY KEY,
   name varchar(256),
   code varchar(6) UNIQUE NOT NULL,
   symbol varchar(4) NOT NULL,
   iso varchar(6),
   deleted boolean default false
);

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
   default_currency_id varchar(6) references currencies(id),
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
   description text
);

CREATE TABLE IF NOT EXISTS cities (
   id bigint NOT NULL PRIMARY KEY,
   code varchar(5),
   image text,
   state_id bigint references states(id) NOT NULL,
   enabled boolean default true
);

CREATE TABLE IF NOT EXISTS city_descriptions (
   id bigint PRIMARY KEY,
   city_id bigint references cities(id) NOT NULL,
   language varchar(12),
   name varchar(256),
   description text
);