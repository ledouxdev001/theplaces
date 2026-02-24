DROP SEQUENCE IF EXISTS newsletter_contacts_id_sequence;
DROP TABLE IF EXISTS newsletter_contacts;


CREATE TABLE IF NOT EXISTS newsletter_contacts (
   id bigint PRIMARY KEY,
   email_address varchar(256),
   hash varchar(256),
   language varchar(10),
   creation_date timestamp without time zone,
   confirmed_date timestamp without time zone,
   http_referer text,
   extra text,
   confirmed boolean default FALSE,
   deleted boolean default FALSE
);
CREATE SEQUENCE newsletter_contacts_id_sequence START WITH 2 INCREMENT BY 1;