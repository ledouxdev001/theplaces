INSERT INTO users VALUES(1, 'mario', 'kart');
INSERT INTO users VALUES(2, 'luigi', 'kart');
INSERT INTO listings VALUES(1, 1);
INSERT INTO listing_descriptions VALUES(1, 1, 'EN', 'listing one');
INSERT INTO listing_descriptions VALUES(2, 1, 'FR', 'premier affichage');
INSERT INTO listing_locations VALUES(1, 1, 'canada', 2, 3, 1);
INSERT INTO listing_locations VALUES(2, 1, 'cameroon', 4, 5, 1);
INSERT INTO listing_abuses VALUES(1, 1, 2, 1, 'abuse 1', 'NEW', now(), now());
INSERT INTO listing_abuses VALUES(2, 1, 2, 1, 'abuse 2', 'REVIEWED', now(), now());
