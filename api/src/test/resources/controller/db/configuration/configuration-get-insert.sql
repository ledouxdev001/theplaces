INSERT INTO countries (id, code, alpha_code2, alpha_code3, name_en, name_fr)
VALUES ('afghanistan', '93', 'AF', 'AFG', 'Afghanistan', 'Afghanistan'),
       ('cameroon', '237', 'CM', 'CMR', 'Cameroon', 'Cameroun'),
       ('canada', '1', 'CA', 'CAN', 'Canada', 'Canada');
INSERT INTO states (id, country_id, code, enabled) VALUES (1, 'canada', 'QBC', true),(2, 'canada', 'OTR',true);

INSERT INTO state_descriptions(id,state_id,language,name,title) VALUES(1, 1,'FR','Quebec','Quebec fr');
INSERT INTO state_descriptions(id,state_id,language,name,title) VALUES(2, 1,'EN','Quebec','Quebec en');
INSERT INTO state_descriptions(id,state_id,language,name,title) VALUES(3, 2,'FR','Ontario','Ontario fr');
INSERT INTO state_descriptions(id,state_id,language,name,title) VALUES(4, 2,'EN','Ontario','Ontario en');
INSERT iNTO cities(id,state_id,code,enabled) VALUES (1,1,'btr',true),
                                                    (2,1,'osl',true),
                                                    (3,2,'sju',true);
INSERT INTO city_descriptions(id,city_id,language,name,title,description,url) VALUES(1,1,'FR','Belle Terre','Belle Terre','',NULL);
INSERT INTO city_descriptions(id,city_id,language,name,title,description,url) VALUES(2,1,'EN','Beautiful land','Beautiful land','',NULL);
INSERT INTO city_descriptions(id,city_id,language,name,title,description,url) VALUES(3,2,'FR','charlemagne','charlemagne','',NULL);
INSERT INTO city_descriptions(id,city_id,language,name,title,description,url) VALUES(4,2,'EN','charlemagne','charlemagne','',NULL);
INSERT INTO city_descriptions(id,city_id,language,name,title,description,url) VALUES(5,3,'FR','Saint julien','Saint julien','',NULL);
INSERT INTO city_descriptions(id,city_id,language,name,title,description,url) VALUES(6,3,'EN','Saint Julien','Saint julien','',NULL);

INSERT INTO categories(id, icon, code, parent_id, visible, deleted) VALUES(1, 'icon1', 'M1', null, true, false);
INSERT INTO categories(id, icon, code, parent_id, visible, deleted) VALUES(2, 'icon2', 'L1', null, true, false);

INSERT INTO category_descriptions VALUES(1, 1, 'FR', 'mario', 'mario', 'url1', 'key1, anotherkey1', 'description1');
INSERT INTO category_descriptions VALUES(2, 1, 'EN', 'toad', 'toad', 'url11', 'key11, anotherkey11', 'description11');
INSERT INTO category_descriptions VALUES(3, 2, 'FR', 'luna', 'luna', 'url2', 'ke2, anotherkey2', 'description2');
INSERT INTO category_descriptions VALUES(4, 2, 'EN', 'luigi', 'luigi', 'url22', 'ke22, anotherkey22', 'description22');

INSERT INTO listings(email_address,all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted,country_id,state_id,city_id) VALUES('koko@popom.fr', false, 'Un bel endroit', 2.4, now(), now(), true, false, 'cameroon',1,1);
INSERT INTO listings(email_address,all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted,country_id,state_id,city_id) VALUES('magot.dogot@popom.de', false, 'Un beau ciel bleu', 55.4, now(), now(), true, false, 'cameroon',1,1);
INSERT INTO listings(email_address,all_time_opened,short_link,price,creation_date,last_modification_date,enabled,deleted,country_id,state_id,city_id) VALUES('magot.dogot@popom.de', false, 'Un beau ciel bleu', 55.4, now(), now(), true, false, 'cameroon',2,2);

INSERT INTO listing_categories VALUES(1, 1);
INSERT INTO listing_categories VALUES(2, 1);
INSERT INTO listing_categories VALUES(1, 2);
