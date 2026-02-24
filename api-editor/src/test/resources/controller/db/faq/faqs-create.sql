DROP SEQUENCE IF EXISTS faq_descriptions_id_sequence;
DROP TABLE IF EXISTS faq_descriptions;
DROP SEQUENCE IF EXISTS faqs_id_sequence;
DROP TABLE IF  EXISTS faqs;

CREATE TABLE IF NOT EXISTS faqs (
   id bigint PRIMARY KEY,
   display_order int UNIQUE,
   version bigserial,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default now(),
   deleted boolean default false
);
CREATE SEQUENCE faqs_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS faq_descriptions (
   id bigint PRIMARY KEY,
   faq_id bigint references faqs(id),
   language varchar(12),
   question text,
   answer text
);
CREATE SEQUENCE faq_descriptions_id_sequence START WITH 1 INCREMENT BY 1;