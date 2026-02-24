INSERT INTO users (id, email_address)
VALUES (1, 'email@email.com'),
(2, 'toto@email.com');

INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id) VALUES(1,'koko@popom.fr', false, 2.4, now(), now(), true, false, 1);
INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id) VALUES(2,'magot.dogot@popom.de', false, 55.4, now(), now(), true, false, 1);
INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id) VALUES(3,'koko@popom.fr', false, 2.4, now(), now(), true, false, 2);

INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(1, 1, 1.0, 'FR', 'LEDOUX PLACE fr', 'tagline', 'LEDOUX PLACE', 'ledoux,place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(2, 1, 1.0, 'EN', 'LEDOUX PLACE en', 'tagline', 'LEDOUX PLACE', 'ledoux,place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(3, 2, 1.0, 'FR', 'PLACE fr', 'tagline', 'PLACE FR', 'place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(4, 2, 1.0, 'EN', 'PLACE en', 'tagline', 'LEDOUX PLACE', 'place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(5, 3, 1.0, 'FR', 'Sydney restaurant', 'tagline', 'LEDOUX PLACE', 'sydney,restaurant');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(6, 3, 1.0, 'EN', 'Sydney restaurant en', 'tagline', 'LEDOUX PLACE', 'sydney,restaurant');

INSERT INTO categories (id, code, visible, deleted)
VALUES (1, 'code33', true, false),
       (2, 'code44', false, false);

INSERT INTO category_descriptions(id, category_id, language, name) VALUES(1, 1, 'EN', 'Restaurants');
INSERT INTO category_descriptions(id, category_id, language, name) VALUES(2, 1, 'FR', 'Restaurants');
INSERT INTO category_descriptions(id, category_id, language, name) VALUES(3, 2, 'EN', 'Places');
INSERT INTO category_descriptions(id, category_id, language, name) VALUES(4, 2, 'FR', 'Lieux');

INSERT INTO listing_categories(listing_id,category_id, default_category) VALUES(1, 1, true);
INSERT INTO listing_categories(listing_id,category_id, default_category) VALUES(2, 1, true);
INSERT INTO listing_categories(listing_id,category_id, default_category) VALUES(3, 2, true);

INSERT INTO listing_images(id, listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(1, 1, 1.0, 'test image', 'ok', true, '/assets/img/p1.jpg', false);
INSERT INTO listing_images(id, listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(2, 2, 1.0, 'test image', 'ok', true, '/assets/img/p2.jpg', false);
INSERT INTO listing_images(id, listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(3, 3, 1.0, 'test image', 'ok', true, '/assets/img/p1.jpg', false);

INSERT INTO countries (id)
VALUES ('canada'),
       ('cameroon');

INSERT INTO states (id, country_id, enabled)
VALUES (1, 'canada', true),
       (2, 'canada', true);

INSERT INTO cities (id, state_id, enabled)
VALUES (1, 1, true),
   (2, 1, true),
   (3, 1, true);

INSERT INTO listing_locations(id, listing_id, country_id, state_id, city_id, version, full_address, phone_number, default_location) VALUES(1, 1, 'canada', 1, 1, 1.0, 'Belle terre', '675959475', true);
INSERT INTO listing_locations(id, listing_id, country_id, state_id, city_id, version, full_address, phone_number, default_location) VALUES(2, 2, 'canada', 2, 2, 1.0, 'charlemagne', '675959475', true);
INSERT INTO listing_locations(id, listing_id, country_id, state_id, city_id, version, full_address, phone_number, default_location) VALUES(3, 3, 'canada', 2, 3, 1.0, 'Belle terre', '675959475', false);

INSERT INTO listing_reviews(id, listing_id, author_id, version, message, creation_date, rating,
   deleted) VALUES(1, 1, 1, 1, 'Review 1', now(), 3, false);
INSERT INTO listing_reviews(id, listing_id, author_id, version, parent_id, message, creation_date, rating,
   deleted) VALUES(2, 1, 1, 1, 1, 'Reply to review 1', now(), 3, false);
