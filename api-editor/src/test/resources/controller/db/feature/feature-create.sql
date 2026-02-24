DROP SEQUENCE IF EXISTS feature_descriptions_id_sequence;
DROP TABLE IF EXISTS feature_descriptions;
DROP TABLE IF EXISTS features;

CREATE TABLE IF NOT EXISTS features (
   id varchar(48) PRIMARY KEY,
   icon  varchar(50),
   code varchar(256) UNIQUE,
   visible boolean default true,
   deleted boolean default false
);

CREATE TABLE IF NOT EXISTS feature_descriptions (
   id varchar(6) PRIMARY KEY,
   feature_id varchar(48) references features(id) NOT NULL,
   language varchar(12),
   name varchar(100) NOT NULL,
   description text
);
CREATE SEQUENCE feature_descriptions_id_sequence START WITH 1 INCREMENT BY 1;