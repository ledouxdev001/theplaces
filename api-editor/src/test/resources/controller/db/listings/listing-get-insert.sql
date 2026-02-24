INSERT INTO currencies (id, name, code, symbol, iso) VALUES('950', 'CFA', 'CFA', 'CFA', 'CFA');
INSERT INTO currencies (id, name, code, symbol, iso) VALUES('951', 'DOLLAR US', 'DOLLAR', '$', '$');
INSERT INTO currencies (id, name, code, symbol, iso) VALUES('952', 'DOLLAR CAD', 'CAD', 'CAD', 'CAD');

INSERT INTO countries (id, code, alpha_code2, alpha_code3, name_en, name_fr)
VALUES ('cameroon', '237', 'CM', 'CMR', 'Cameroon', 'Cameroun'),
('canada', '1', 'CA', 'CAN', 'Canada', 'Canada'),
('united_states', '1', 'US', 'USA', 'United States', 'États Unis');

INSERT INTO states (id, country_id, code)
VALUES (1, 'united_states', 'CA');
INSERT INTO state_descriptions (id, state_id, language, name)
VALUES (1, 1, 'FR', 'Californie');
INSERT INTO state_descriptions (id, state_id, language, name)
VALUES (2, 1, 'EN', 'California');
INSERT INTO cities (id, state_id, image, code)
VALUES (1, 1, '/assets/img/place1.jpg', 'LA');
INSERT INTO city_descriptions (id, city_id, language, name)
VALUES (1, 1, 'FR', 'Los Angeles');
INSERT INTO city_descriptions (id, city_id, language, name)
VALUES (2, 1, 'EN', 'Los Angeles');

INSERT INTO users (id, first_name, last_name, email_address, hash_password, language, enabled, deleted)
VALUES (1, 'luigi', 'Kart', 'luigi.kart@hogoplaces.com', 'luigi', 'EN', true, false),
(2, 'Mario', 'Kart', 'mario.kart@hogoplaces.com', 'mario', 'EN', true, false);

INSERT INTO categories(id, icon, image, visible, deleted, display_on_home_page, home_page_color, code) VALUES(1, 'la la-cutlery', '/img/cat1.jpg', true, false, true, 'primary', 'restaurant');
INSERT INTO categories(id, icon, image, visible, deleted, display_on_home_page, home_page_color, code) VALUES(2, 'la la-map-marker', '/img/cat1.jpg', true, false, true, 'success', 'places');
INSERT INTO categories(id, icon, image, visible, deleted, display_on_home_page, home_page_color, code) VALUES(3, 'la la-shopping-cart', '/img/cat1.jpg', true, false, true, 'warning', 'shopping');

INSERT INTO category_descriptions(id, category_id, language, name) VALUES(1, 1, 'EN', 'Restaurants');
INSERT INTO category_descriptions(id, category_id, language, name) VALUES(2, 1, 'FR', 'Restaurants');
INSERT INTO category_descriptions(id, category_id, language, name) VALUES(3, 2, 'EN', 'Places');
INSERT INTO category_descriptions(id, category_id, language, name) VALUES(4, 2, 'FR', 'Lieux');
INSERT INTO category_descriptions(id, category_id, language, name) VALUES(5, 3, 'EN', 'Shopping');
INSERT INTO category_descriptions(id, category_id, language, name) VALUES(6, 3, 'FR', 'Shopping');

INSERT INTO features(id, icon, label_en, label_fr) VALUES('accept_bank', 'la la-cc-mastercard', 'Accepts Bank Cards', 'Accepte les cartes bancaires');
INSERT INTO features(id, icon, label_en, label_fr) VALUES('parking_bicycle', 'la la-bicycle', 'Bicycle Parking', 'Stationnement pour vélos');
INSERT INTO features(id, icon, label_en, label_fr) VALUES('accept_wheel_chair', 'la la-wheelchair', 'Wheel Chair', 'Fauteuil Roulant');
INSERT INTO features(id, icon, label_en, label_fr) VALUES('internet', 'la la-wifi', 'Internet', 'Internet');

INSERT INTO social_medias(id, type, icon) VALUES('facebook', 'FACEBOOK', 'fab fa-facebook');
INSERT INTO social_medias(id, type, icon) VALUES('twitter', 'TWITTER', 'fab fa-twitter');
INSERT INTO social_medias(id, type, icon) VALUES('instagram', 'INSTAGRAM', 'fab fa-instagram');
INSERT INTO social_medias(id, type, icon) VALUES('youtube', 'YOUTUBE', 'fab fa-youtube');

INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id, version, status) VALUES(1,'koko@popom.fr', false, 2.4, now(), now(), true, false, 1, 1, 'ONLINE');
INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id, version, status) VALUES(2,'magot.dogot@popom.de', false, 55.4, now(), now(), true, false, 1, 1, 'ONLINE');
INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id, version, status) VALUES(3,'koko@popom.fr', false, 2.4, now(), now(), true, false, 2, 1, 'ONLINE');

INSERT INTO listing_locations(id, listing_id, country_id, state_id, city_id, version, full_address, phone_number, default_location) VALUES(1, 1, 'united_states', 1, 1, 1.0, 'Belle terre', '675959475', true);
INSERT INTO listing_locations(id, listing_id, country_id, state_id, city_id, version, full_address, phone_number, default_location) VALUES(2, 2, 'canada', 1, 1, 1.0, 'charlemagne', '675959475', true);
INSERT INTO listing_locations(id, listing_id, country_id, state_id, city_id, version, full_address, phone_number, default_location) VALUES(3, 2, 'canada', 1, 1, 1.0, 'Belle terre', '675959475', false);
INSERT INTO listing_locations(id, listing_id, country_id, state_id, city_id, version, full_address, phone_number, default_location) VALUES(4, 3, 'canada', 1, 1, 1.0, 'charlemagne', '675959475', true);

INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(1, 1, 1.0, 'FR', 'LEDOUX PLACE fr', 'tagline', 'LEDOUX PLACE', 'ledoux,place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(2, 1, 1.0, 'EN', 'LEDOUX PLACE en', 'tagline', 'LEDOUX PLACE', 'ledoux,place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(3, 2, 1.0, 'FR', 'PLACE fr', 'tagline', 'PLACE FR', 'place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(4, 2, 1.0, 'EN', 'PLACE en', 'tagline', 'LEDOUX PLACE', 'place');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(5, 3, 1.0, 'FR', 'Sydney restaurant', 'tagline', 'LEDOUX PLACE', 'sydney,restaurant');
INSERT INTO listing_descriptions(id, listing_id, version, language, name, tag_line, description, tags) VALUES(6, 3, 1.0, 'EN', 'Sydney restaurant en', 'tagline', 'LEDOUX PLACE', 'sydney,restaurant');

INSERT INTO listing_categories(listing_id,category_id, default_category) VALUES(1, 1, true);
INSERT INTO listing_categories(listing_id,category_id, default_category) VALUES(1, 2, false);
INSERT INTO listing_categories(listing_id,category_id, default_category) VALUES(2, 1, true);
INSERT INTO listing_categories(listing_id,category_id, default_category) VALUES(3, 2, true);



