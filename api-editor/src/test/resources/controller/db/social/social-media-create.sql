DROP TABLE IF EXISTS social_medias;
CREATE TABLE IF NOT EXISTS social_medias (
   id VARCHAR(20) PRIMARY KEY,
   type  varchar(25),
   icon varchar(100) NOT NULL,
   visible boolean default false
   );
