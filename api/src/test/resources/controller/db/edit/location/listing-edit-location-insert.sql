
INSERT INTO users VALUES (1, 'email@email.com');

INSERT INTO listings (id, email_address, user_id)
VALUES (1, 'dariobalotelli@chiello.it', 1);

INSERT INTO countries (id, name_en, name_fr)
VALUES ('cameroon', 'Cameroon', 'Cameroun'),
       ('germany', 'Germany', 'Allemagne');

INSERT INTO states VALUES (1, 'cameroon'), (2, 'germany');

INSERT INTO cities VALUES (1, 1), (2, 2), (3, 2);

INSERT INTO listing_locations (id, listing_id, country_id, state_id, city_id, full_address, phone_number, email_address,
website, version)
VALUES (1, 1, 'germany', 2, 2, 'KleinStrasse 45, Wolfsburg', '5464567904', 'baelung@spring.de',
'https://www.baelung.com/', 1);

