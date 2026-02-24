DROP SEQUENCE IF EXISTS customers_id_sequence;
DROP TABLE IF EXISTS customers;

CREATE TABLE IF NOT EXISTS customers (
   id bigint PRIMARY KEY,
   name varchar(256),
   display_order int default null,
   logo text,
   enabled boolean default false,
   deleted boolean default false
);
CREATE SEQUENCE customers_id_sequence START WITH 1 INCREMENT BY 1;