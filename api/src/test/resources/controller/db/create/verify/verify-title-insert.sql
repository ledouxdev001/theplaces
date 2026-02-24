INSERT INTO users (id, email_address)
VALUES (1, 'koko@popom.fr'),
       (2, 'mario@popom.fr'),
       (3, 'luigi@popom.fr');

INSERT INTO listings (id, email_address, user_id, price)
VALUES (1, 'email@email.com', 1, 2.0),
       (2, 'myemail@email.com', 2, 2.0),
       (3, 'logo@email.com', 3, 2.0),
       (4, 'hogo@email.com', 2, 2.0);

INSERT INTO listing_descriptions (id, listing_id, language, tag_line, name, description)
VALUES (1, 1, 'EN', 'tagline', 'The Caveurs', 'Buvons et mangeons à notre santé'),
       (2, 1, 'FR', 'tagline', 'Les Caveurs', 'Buvons et mangeons à notre santé'),
       (3, 2, 'EN', 'tagline', 'Hotel', 'Buvons et mangeons à notre santé'),
       (4, 2, 'FR', 'tagline', 'Hotel', 'Buvons et mangeons à notre santé'),
       (5, 3, 'EN', 'tagline', 'Restaurant', 'Buvons et mangeons à notre santé'),
       (6, 3, 'FR', 'tagline', 'Restaurant', 'Buvons et mangeons à notre santé'),
       (7, 4, 'EN', 'tagline', 'Plage', 'Buvons et mangeons à notre santé'),
       (8, 4, 'FR', 'tagline', 'Plage', 'Buvons et mangeons à notre santé');