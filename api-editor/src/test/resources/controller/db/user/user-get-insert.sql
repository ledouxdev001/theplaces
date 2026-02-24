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

INSERT INTO users (id, first_name, last_name, language, email_address)
VALUES (1, 'Godo', 'Martin Camisa', 'FR', 'godo@gmail.com'),
       (2, 'Goam', 'Gilles', 'EN', 'goam@gmail.com'),
       (3, 'Mani', 'Irene', 'FR', 'mani@gmail.com'),
       (4, 'Kern', 'Jackson', 'EN', 'gkern@gmail.com');

INSERT INTO user_localizations (user_id, country_id, state_id, city_id)
VALUES (1, 'cameroon', 1, 1),
       (2, 'cameroon', 1, 1),
       (3, 'tchad', 1, 1),
       (4, 'angola', 1, 1);


INSERT INTO user_images (id, user_id, version, client_id, original_name, extension)
VALUES (1, 1, 1, 'Godoof948', 'maphoto1.png', '/png'),
       (2, 3, 1, 'imgdofgof948', 'ekdkk.jpeg', '/jpeg'),
       (3, 4, 1, 'Godookkjhf948', 'png1,png', '/png');
