DROP SEQUENCE IF EXISTS  testimonials_id_sequence;
DROP TABLE IF EXISTS testimonials;

CREATE TABLE IF NOT EXISTS testimonials (
   id bigint PRIMARY KEY,
   author varchar(256),
   location varchar(256),
   image text,
   comment text,
   deleted boolean default false
);
CREATE SEQUENCE testimonials_id_sequence START WITH 1 INCREMENT BY 1;