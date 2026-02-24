
INSERT INTO categories
VALUES (1, 'image de shopping', 'icon', 'code33', null, true, false),
       (2, 'images de santé', 'icons', 'code44', null, true, false);

INSERT INTO category_descriptions VALUES(1, 1, 'FR', 'mario', 'mario', 'url1', 'key1, anotherkey1', 'description1');
INSERT INTO category_descriptions VALUES(2, 1, 'EN', 'toad', 'toad', 'url11', 'key11, anotherkey11', 'description11');
INSERT INTO category_descriptions VALUES(3, 2, 'FR', 'luna', 'luna', 'url2', 'ke2, anotherkey2', 'description2');
INSERT INTO category_descriptions VALUES(4, 2, 'EN', 'luigi', 'luigi', 'url22', 'ke22, anotherkey22', 'description22');

INSERT INTO countries (id,  code,  alpha_code2,  alpha_code3,  name_fr,  name_en)
VALUES ('cameroon', 'CMR',  '37', 'CMR', 'Cameroun', 'Cameroon'),
       ('germany', 'GER',  '49', 'GMY', 'Allemagne', 'Germany');

INSERT INTO states (id, country_id, code, name, enabled)
VALUES (1, 'cameroon', 'LIT', 'littoral', true),
       (2, 'germany', 'l', 'll', true);

INSERT INTO cities (id, state_id, code, name, enabled)
VALUES (1, 1, 'DLA', 'Douala', true),
       (2, 2, ' ', ' ', true);

INSERT INTO listings(email_address,all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted,country_id,state_id,city_id) VALUES('koko@popom.fr', false, 'Un bel endroit', 2.4, now(), now(), true, false, 'cameroon',1,1);
INSERT INTO listings(email_address,all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted,country_id,state_id,city_id) VALUES('magot.dogot@popom.de', false, 'Un beau ciel bleu', 55.4, now(), now(), true, false, 'cameroon',1,1);
INSERT INTO listings(email_address,all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted,country_id,state_id,city_id) VALUES('magot.dogot@popom.de', false, 'Un beau ciel bleu', 55.4, now(), now(), true, false, 'germany',1,2);

INSERT INTO listing_categories(listing_id,category_id) VALUES(1, 1);
INSERT INTO listing_categories(listing_id,category_id) VALUES(2, 1);
INSERT INTO listing_categories(listing_id,category_id) VALUES(3, 1);

INSERT INTO listing_images(listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(1, 1.0, 'test image', 'ok', true, 'url', false);
INSERT INTO listing_images(listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(2, 1.0, 'test image', 'ok', true, 'url', false);
INSERT INTO listing_images(listing_id,version,name,original_name,default_image,image_url,deleted) VALUES(3, 1.0, 'test image', 'ok', true, 'url', false);

INSERT INTO listing_descriptions(listing_id,version,language,title,tag_line,name,description,tags) VALUES(1, 1.0,'FR', 'LEDOUX PLACE fr', 'tagline', 'LEDOUX PLACE', '', '');
INSERT INTO listing_descriptions(listing_id,version,language,title,tag_line,name,description,tags) VALUES(1, 1.0,'EN', 'LEDOUX PLACE en', 'tagline', 'LEDOUX PLACE', '', '');
INSERT INTO listing_descriptions(listing_id,version,language,title,tag_line,name,description,tags) VALUES(2, 1.0,'FR', 'PLACE fr', 'tagline', 'PLACE FR', '', '');
INSERT INTO listing_descriptions(listing_id,version,language,title,tag_line,name,description,tags) VALUES(2, 1.0,'EN', 'PLACE en', 'tagline', 'LEDOUX PLACE', '', '');


INSERT INTO listing_open_hours (listing_id,version,days,closed,opening_hour,closing_hour) VALUES (1 ,1 ,'SATURDAY',false,'08:00','17:00');
INSERT INTO listing_open_hours (listing_id,version,days,closed,opening_hour,closing_hour) VALUES (1,1,'SUNDAY',true,'','');
INSERT INTO listing_open_hours (listing_id,version,days,closed,opening_hour,closing_hour) VALUES (1,1,'MONDAY',false,'08:00','17:00');
INSERT INTO listing_open_hours (listing_id,version,days,closed,opening_hour,closing_hour) VALUES (1,1,'TUESDAY',false,'08:00','17:00');
INSERT INTO listing_open_hours (listing_id,version,days,closed,opening_hour,closing_hour) VALUES (1,1,'WEDNESDAY',true,'','');
INSERT INTO listing_open_hours (listing_id,version,days,closed,opening_hour,closing_hour) VALUES (2,1,'SATURDAY',false,'08:00','17:00');
INSERT INTO listing_open_hours (listing_id,version,days,closed,opening_hour,closing_hour) VALUES (2,1,'MONDAY',false,'08:00','17:00');
INSERT INTO listing_open_hours (listing_id,version,days,closed,opening_hour,closing_hour) VALUES (2,1,'SATURDAY',false,'12:00','14:00');

INSERT INTO listing_addresses (listing_id, version, full_address, phone_number, country_id) VALUES (1, 1.0, 'Douala Cameroon', '675959475', 'cameroon');
INSERT INTO listing_addresses (listing_id, version, full_address, phone_number, country_id) VALUES (2, 1.0, 'Douala Cameroon', '675959475', 'cameroon');
INSERT INTO listing_addresses (listing_id, version, full_address, phone_number, country_id) VALUES (3, 1.0, 'canada Cameroon', '675959475', 'cameroon');