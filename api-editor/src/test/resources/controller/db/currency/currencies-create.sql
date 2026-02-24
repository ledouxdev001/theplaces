DROP TABLE IF EXISTS currencies;
CREATE TABLE IF NOT EXISTS currencies (
   id varchar(6) NOT NULL PRIMARY KEY,
   name varchar(256),
   code varchar(6) UNIQUE NOT NULL,
   symbol varchar(4) NOT NULL,
   iso varchar(6),
   visible boolean default false
);