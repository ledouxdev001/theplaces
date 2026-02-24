DROP SEQUENCE IF EXISTS contact_us_id_sequence;
DROP TABLE IF EXISTS contact_us;

CREATE TABLE IF NOT EXISTS contact_us (
   id bigint PRIMARY KEY,
   name varchar(256),
   email_address varchar(256),
   message text,
   language varchar(10),
   creation_date timestamp without time zone,
   confirmed_date timestamp without time zone,
   confirmed boolean default FALSE,
   deleted boolean default FALSE
);
CREATE SEQUENCE contact_us_id_sequence START WITH 2 INCREMENT BY 1;