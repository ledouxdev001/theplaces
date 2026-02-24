INSERT INTO users (id, email_address)
VALUES (1, 'email@email.com');

INSERT INTO categories (id, code, visible)
VALUES (1, 'code33', true),
       (2, 'code44', false);

INSERT INTO countries (id,  code,  alpha_code2,  alpha_code3,  name_fr,  name_en)
VALUES ('cameroon', 'CMR'),
       ('germany', 'GER');

INSERT INTO states (id, country_id, enabled)
VALUES (1, 'cameroon', true),
       (2, 'cameroon', true);

INSERT INTO cities (id, state_id, enabled)
VALUES (1, 1, true),
       (2, 2, true);

INSERT INTO listings(email_address, user_id, all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted)
VALUES('koko@popom.fr', 1, false, 'Un bel endroit', 2.4, now(), now(), true, false);
INSERT INTO listings(email_address, user_id, all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted)
VALUES('magot.dogot@popom.de', 1, false, 'Un beau ciel bleu', 55.4, now(), now(), true, false);
INSERT INTO listings(email_address, user_id, all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted)
VALUES('magot.dogot@popom.de', 1, false, 'Un beau ciel bleu', 55.4, now(), now(), true, false);

INSERT INTO listing_descriptions(listing_id,version,language,title,tag_line,name,description,tags)
VALUES(1, 1.0,'FR', 'LEDOUX PLACE fr', 'tagline', 'LEDOUX PLACE', '', '');
INSERT INTO listing_descriptions(listing_id,version,language,title,tag_line,name,description,tags)
VALUES(1, 1.0,'EN', 'LEDOUX PLACE en', 'tagline', 'LEDOUX PLACE', '', '');
INSERT INTO listing_descriptions(listing_id,version,language,title,tag_line,name,description,tags)
VALUES(2, 1.0,'FR', 'PLACE fr', 'tagline', 'PLACE FR', '', '');
INSERT INTO listing_descriptions(listing_id,version,language,title,tag_line,name,description,tags)
VALUES(2, 1.0,'EN', 'PLACE en', 'tagline', 'LEDOUX PLACE', '', '');

INSERT INTO listing_open_hours (listing_id, days, closed, opening_hour, closing_hour)
VALUES (1, 'MONDAY', false, '08:00', '17:00'),
       (1, 'TUESDAY', false, '09:00', '17:00'),
       (1, 'WEDNESDAY', false, '08:00', '13:00'),
       (1, 'THURSDAY', false, '08:00', '17:00');

INSERT INTO listing_socials (listing_id, type, url)
VALUES (1, 'FACEBOOK', 'https://www.facebook.com/lescaveurs/'),
       (1, 'YOUTUBE', 'https://www.youtube.fr/lescaveurs/'),
       (1, 'TWITTER', 'https://www.twitter.com/lescaveurs/');

INSERT INTO listing_categories (listing_id, category_id)
VALUES (1, 1),
       (1, 2);

INSERT INTO listing_images(listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(1, 1.0, 'test image', 'ok', true, 'url', false);
INSERT INTO listing_images(listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(2, 1.0, 'test image', 'ok', true, 'url', false);
INSERT INTO listing_images(listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(3, 1.0, 'test image', 'ok', true, 'url', false);