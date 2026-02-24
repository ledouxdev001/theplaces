DROP SEQUENCE IF EXISTS banner_images_id_sequence;
DROP TABLE IF EXISTS banner_images;
DROP SEQUENCE IF EXISTS banners_id_sequence;
DROP TABLE IF EXISTS banners;


CREATE TABLE IF NOT EXISTS banners (
   id bigint PRIMARY KEY,
   type varchar(10),
   section varchar(20),
   name varchar(256),
   version bigint,
   display_order bigint,
   enabled boolean default false,
   deleted boolean default false,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default NULL
);
CREATE SEQUENCE banners_id_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE IF NOT EXISTS banner_images (
   id bigint PRIMARY KEY,
   client_id varchar(256) NOT NULL,
   banner_id bigint references banners(id) NOT NULL,
   default_image boolean default false,
   original_name varchar(256),
   extension varchar(5),
   mime_type varchar(256),
   version bigint,
   enabled boolean default false,
   deleted boolean default false,
   creation_date timestamp without time zone default now(),
   last_modification_date timestamp without time zone default NULL
);
CREATE SEQUENCE banner_images_id_sequence START WITH 1 INCREMENT BY 1;
