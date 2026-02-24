INSERT INTO currencies (id, name, code, symbol, iso) VALUES('950', 'CFA', 'CFA', 'CFA', 'CFA');

INSERT INTO countries (id, code, alpha_code2, alpha_code3, name_en, name_fr)
VALUES ('cameroon', '237', 'CM', 'CMR', 'Cameroon', 'Cameroun');

INSERT INTO users (id, first_name, last_name, email_address, hash_password, language, enabled, deleted)
VALUES (1, 'luigi', 'Kart', 'luigi.kart@hogoplaces.com', 'luigi', 'EN', true, false);

INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id, version, status) VALUES(1,'koko@popom.fr', false, 2.4, now(), now(), true, false, 1, 1, 'IN_REVIEW');
INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id, version, status) VALUES(2,'magot.dogot@popom.de', false, 55.4, now(), now(), true, false, 1, 1, 'IN_REVIEW');
INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id, version, status) VALUES(3,'koko@popom.fr', false, 2.4, now(), now(), true, false, 1, 1, 'IN_REVIEW');
