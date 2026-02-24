
INSERT INTO categories (id, image, icon, code)
VALUES (1, '/v1/categories/1/images/default', 'la la-icon1', 'code1'),
       (2, '/v1/categories/2/images/default', 'la la-icon2', 'code2'),
       (3, '/v1/categories/3/images/default', 'la la-icon3', 'code3'),
       (4, '/v1/categories/4/images/default', 'la la-icon4', 'code4');


INSERT INTO category_descriptions (id, category_id, language, name)
VALUES (1, 2, 'EN', 'Art'),
       (2, 2, 'FR', 'Art'),
       (3, 3, 'EN', 'Histoiry'),
       (4, 3, 'FR', 'Histoire'),
       (5, 4, 'EN', 'Geo'),
       (6, 4, 'FR', 'Math'),
       (7, 1, 'EN', 'Shopping'),
       (8, 1, 'FR', 'Sport');


INSERT INTO countries (id, name_fr, name_en, code, alpha_code2, alpha_code3)
VALUES ('cameroon', 'Cameroun', 'Cameroon', 'code1', '27', 'CAM'),
       ('nigeria', 'Nigeria', 'Nigeria', 'code2', '23', 'NGR'),
       ('tchad', 'Tchad', 'Tchad', 'code3', '45', 'TCD'),
       ('congo', 'Congo RD', 'RD Congo', 'code4', '55', 'CON'),
       ('angola', 'Angola', 'Angola', 'code5', '65', 'ANG');


INSERT INTO states (id, country_id, code)
VALUES (1, 'cameroon', 'code1'),
       (2, 'cameroon', 'code2'),
       (3, 'cameroon', 'code3'),
       (4, 'nigeria', 'code4'),
       (5, 'nigeria', 'code5'),
       (6, 'cameroon', 'code6'),
       (7, 'angola', 'code7'),
       (8, 'angola', 'code8');

INSERT INTO state_descriptions (id, state_id, name, language)
VALUES (1, 1, 'Nord', 'FR'),(2, 1, 'North', 'EN'),(3, 2, 'Ouest', 'FR'),(4, 2, 'North', 'EN'),
       (5, 3, 'Nord-Ouest', 'FR'),(6, 3, 'Western North', 'EN'),(7, 4, 'Kano', 'FR'),(8, 4, 'Kano', 'EN'),
       (9, 5, 'Adamaoua', 'FR'),(10, 5, 'Adamaoua', 'EN'),(11, 6, 'Riviere', 'FR'),(12, 6, 'River', 'EN'),
       (13, 7, 'Ada', 'FR'),(14, 7, 'Adama', 'EN'),(15, 8, 'Riv', 'FR'),(16, 8, 'Rive', 'EN');

INSERT INTO cities (id, name, state_id)
VALUES (1, 'cameroon', 1),(2, 'camer', 1), (3, 'gome', 2),(4, 'came', 2),(5, 'oon', 3),(6, 'eroon', 4),
       (7, 'camen', 5),(8, 'camercity', 5), (9, 'gomeVille', 6),(10, 'cameVille', 6),(11, 'Toon', 7),(12, 'eryoon', 8);

INSERT INTO city_descriptions (id, city_id, name, language)
VALUES (1, 1, 'Nord', 'FR'),(2, 1, 'North', 'EN'),(3, 2, 'Ouest', 'FR'),(4, 2, 'North', 'EN'),
       (5, 3, 'Nord-Ouest', 'FR'),(6, 3, 'Western North', 'EN'),(7, 4, 'Kano', 'FR'),(8, 4, 'Kano', 'EN'),
       (9, 5, 'Adamaoua', 'FR'),(10, 5, 'Adamaoua', 'EN'),(11, 6, 'Riviere', 'FR'),(12, 6, 'River', 'EN'),
       (13, 7, 'Ada', 'FR'),(14, 7, 'Adama', 'EN'),(15, 8, 'Riv', 'FR'),(16, 8, 'Rive', 'EN');

INSERT INTO users (id, first_name, language, email_address)
VALUES (1, 'Godo', 'FR', 'godo@gmail.com'),
       (2, 'Goam', 'EN', 'goam@gmail.com'),
       (3, 'Mani', 'FR', 'mani@gmail.com'),
       (4, 'Kern', 'EN', 'gkern@gmail.com');

INSERT INTO user_localizations (user_id, country_id, state_id, city_id)
VALUES (1, 'cameroon', 1, 1),
       (2, 'cameroon', 1, 1),
       (3, 'tchad', 1, 1),
       (4, 'angola', 1, 1);


INSERT INTO user_images (id, user_id, version, client_id, original_name, extension)
VALUES (1, 1, 1, 'Godoof948', 'maphoto1.png', '/png'),
       (2, 3, 1, 'imgdofgof948', 'ekdkk.jpeg', '/jpeg'),
       (3, 4, 1, 'Godookkjhf948', 'png1,png', '/png');

INSERT INTO listings (id, email_address, version, user_id)
VALUES (1, 'podoof948@fkfk.fr', 1, 1),
       (2, 'u948@fkfk.fr', 1, 2),
       (3, 'Godo48@fkfk.fr', 1, 3),
       (4, 'godoo8@fkfk.fr', 1, 4),
       (5, 'gooof@fkfwuk.fr', 1, 4);

INSERT INTO listing_categories (listing_id, category_id, default_category)
VALUES (1, 1, true),
       (1, 2, false),
       (1, 3, false),
       (2, 2, true),
       (3, 2, true),
       (4, 3, true),
       (4, 1, false),
       (5, 1, false);

INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(1, 1, 1.0, 'FR', 'LEDOUX PLACE fr', 'tagline', 'LEDOUX PLACE', 'ledoux,place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(2, 1, 1.0, 'EN', 'LEDOUX PLACE en', 'tagline', 'LEDOUX PLACE', 'ledoux,place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(3, 2, 1.0, 'FR', 'PLACE fr', 'tagline', 'PLACE FR', 'place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(4, 2, 1.0, 'EN', 'PLACE en', 'tagline', 'LEDOUX PLACE', 'place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(5, 3, 1.0, 'FR', 'Sydney restaurant', 'tagline', 'LEDOUX PLACE', 'sydney,restaurant');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(6, 3, 1.0, 'EN', 'Sydney restaurant en', 'tagline', 'LEDOUX PLACE', 'sydney,restaurant');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(7, 4, 1.0, 'FR', 'Les caveurs', 'tagline', 'PLACE FR', 'caveurs');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(8, 4, 1.0, 'EN', 'The caveurs', 'tagline', 'LEDOUX PLACE', 'caveurs');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(9, 5, 1.0, 'FR', 'Mama Yossa BHB', 'tagline', 'LEDOUX PLACE', 'yossa');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags)
      VALUES(10, 5, 1.0, 'EN', 'Mama Yossa BHB en', 'tagline', 'LEDOUX PLACE', 'yossa');


INSERT INTO listing_favourites(user_id, listing_id) VALUES (1, 1);
INSERT INTO listing_favourites(user_id, listing_id) VALUES (2, 1);
INSERT INTO listing_favourites(user_id, listing_id) VALUES (2, 2);

INSERT INTO listing_reviews(id, listing_id, author_id, version, message, creation_date, rating,
					deleted) VALUES(1, 1, 1, 1, 'Review 1', now(), 3, false);
INSERT INTO listing_reviews(id, listing_id, author_id, version, parent_id, message, creation_date, rating,
			 deleted) VALUES(2, 1, 3, 1, 1, 'Reply to review 1', now(), 3, false);
INSERT INTO listing_reviews(id, listing_id, author_id, version, message, creation_date, rating,
			deleted) VALUES(3, 1, 1, 1, 'Review 2', now(), 3, false);

INSERT INTO listing_reviews(id, listing_id, author_id, version, message, creation_date, rating,
      deleted) VALUES(4, 1, 2, 1, 'Review 3', now(), 5, false);

INSERT INTO listing_ratings VALUES (1, 1, 3.5, 1, now(), null);


INSERT INTO listing_images(id, listing_id,version,client_id,original_name, extension,default_image,mime_type,deleted)
VALUES(1, 1, 1.0, 'client_id_1', 'p1.jpg', 'jpg', true, 'image/jpg', false);
INSERT INTO listing_images(id, listing_id,version,client_id,original_name, extension,default_image,mime_type,deleted)
VALUES(2, 2, 1.0, 'client_id_2', 'p1.jpg', 'jpg', true, 'image/jpg', false);
INSERT INTO listing_images(id, listing_id,version,client_id,original_name, extension,default_image,mime_type,deleted)
VALUES(3, 3, 1.0, 'client_id_3', 'p1.jpg', 'jpg', true, 'image/jpg', false);
INSERT INTO listing_images(id, listing_id,version,client_id,original_name, extension,default_image,mime_type,deleted)
VALUES(4, 4, 1.0, 'client_id_4', 'p1.jpg', 'jpg', true, 'image/jpg', false);
INSERT INTO listing_images(id, listing_id,version,client_id,original_name, extension,default_image,mime_type,deleted)
VALUES(5, 5, 1.0, 'client_id_5', 'p1.jpg', 'jpg', true, 'image/jpg', false);


