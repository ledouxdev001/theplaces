INSERT INTO users (id, first_name, last_name, email_address, hash_password, language, enabled, deleted)
VALUES (1, 'luigi', 'Kart', 'luigi.kart@hogoplaces.com', 'luigi', 'EN', true, false);

INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id)
VALUES(1,'koko@popom.fr', false, 2.4, now(), now(), true, false, 1);

INSERT INTO listing_faqs(id, listing_id) VALUES(2, 1);
INSERT INTO listing_faqs(id, listing_id) VALUES(3, 1);

INSERT INTO listing_faq_descriptions(id, faq_id, version, language, name, description) VALUES(3, 2, 1, 'FR', 'Question 1er', 'Description 1er');
INSERT INTO listing_faq_descriptions(id, faq_id, version, language, name, description) VALUES(4, 2, 1, 'EN', 'Question 1st', 'Description 1st');
INSERT INTO listing_faq_descriptions(id, faq_id, version, language, name, description) VALUES(5, 3, 1, 'FR', 'Question 2e', 'Description 2e');
INSERT INTO listing_faq_descriptions(id, faq_id, version, language, name, description) VALUES(6, 3, 1, 'EN', 'Question 2nd', 'Description 2nd');
