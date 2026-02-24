DROP SEQUENCE IF EXISTS listing_faq_descriptions_id_sequence;
DROP TABLE IF EXISTS listing_faq_descriptions;
DROP SEQUENCE IF EXISTS listing_faqs_id_sequence;
DROP TABLE IF EXISTS listing_faqs;
DROP INDEX IF EXISTS listing_faq_descriptions_name_idx;
DROP TABLE IF EXISTS listings;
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
CREATE UNIQUE INDEX listing_faq_descriptions_name_idx ON listing_faq_descriptions(faq_id, language);