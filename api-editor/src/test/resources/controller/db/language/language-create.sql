DROP TABLE IF EXISTS languages;
CREATE TABLE IF NOT EXISTS languages (
   id VARCHAR(6) PRIMARY KEY,
   name varchar(255) NOT NULL,
   code  varchar(6) UNIQUE ,
   enabled boolean default false
);