
DROP TABLE IF EXISTS users;
DROP SEQUENCE IF EXISTS users_id_sequence;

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
CREATE SEQUENCE users_id_sequence START WITH 1 INCREMENT BY 1;