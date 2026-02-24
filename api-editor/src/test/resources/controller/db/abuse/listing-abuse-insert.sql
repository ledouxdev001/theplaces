INSERT INTO users (id, first_name, last_name, email_address, hash_password, language, enabled, deleted)
VALUES (1, 'luigi', 'Kart', 'luigi.kart@hogoplaces.com', 'luigi', 'EN', true, false),
(2, 'Mario', 'Kart', 'mario.kart@hogoplaces.com', 'mario', 'EN', true, false);

INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id, version, status) VALUES(1,'koko@popom.fr', false, 2.4, now(), now(), true, false, 1, 1, 'ONLINE');

INSERT INTO listing_abuses VALUES(1, 1, 2, 1, 'abuse 1', 'IN_REVIEW', now(), now());
