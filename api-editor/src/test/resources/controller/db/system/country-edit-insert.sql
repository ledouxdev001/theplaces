INSERT INTO currencies (id, name, code, symbol, iso) VALUES('950', 'CFA', 'CFA', 'CFA', 'CFA');
INSERT INTO currencies (id, name, code, symbol, iso) VALUES('951', 'DOLLAR US', 'DOLLAR', '$', '$');
INSERT INTO currencies (id, name, code, symbol, iso) VALUES('952', 'DOLLAR CAD', 'CAD', 'CAD', 'CAD');

			INSERT INTO countries (id, code, alpha_code2, alpha_code3, name_en, name_fr, default_currency_id)
			VALUES ('cameroon', '237', 'CM', 'CMR', 'Cameroon', 'Cameroun', '951');

			INSERT INTO states (id, country_id, code)
			VALUES (1, 'cameroon', 'LIT');
			INSERT INTO state_descriptions (id, state_id, language, name)
			VALUES (1, 1, 'FR', 'Littoral');
			INSERT INTO state_descriptions (id, state_id, language, name)
			VALUES (2, 1, 'EN', 'Littoral');

			INSERT INTO cities (id, state_id, image, code)
			VALUES (1, 1, '/assets/img/place1.jpg', 'DLA');
			INSERT INTO city_descriptions (id, city_id, language, name)
			VALUES (1, 1, 'FR', 'Douala');
			INSERT INTO city_descriptions (id, city_id, language, name)
			VALUES (2, 1, 'EN', 'Douala');

			INSERT INTO states (id, country_id, code)
			VALUES (2, 'cameroon', 'OU');
			INSERT INTO state_descriptions (id, state_id, language, name)
			VALUES (3, 2, 'FR', 'Ouest');
			INSERT INTO state_descriptions (id, state_id, language, name)
			VALUES (4, 2, 'EN', 'West');

			INSERT INTO cities (id, state_id, image,code)
			VALUES (2, 2, '/assets/img/place1.jpg','BAF');
			INSERT INTO city_descriptions (id, city_id, language, name)
			VALUES (3, 2, 'FR', 'Bafoussam');
			INSERT INTO city_descriptions (id, city_id, language, name)
			VALUES (4, 2, 'EN', 'Bafoussam');

			INSERT INTO cities (id, state_id, image,code)
			VALUES (3, 2, '/assets/img/place1.jpg', 'BAL');
			INSERT INTO city_descriptions (id, city_id, language, name)
			VALUES (5, 2, 'FR', 'Baleng');
			INSERT INTO city_descriptions (id, city_id, language, name)
			VALUES (6, 2, 'EN', 'Baleng');
