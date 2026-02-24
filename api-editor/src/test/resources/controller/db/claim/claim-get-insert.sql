INSERT INTO users VALUES(1, 'mario', 'kart');
INSERT INTO users VALUES(2, 'luigi', 'kart');
INSERT INTO listings VALUES(1, 1);
INSERT INTO listing_descriptions VALUES(1, 1, 'EN', 'claim one');
INSERT INTO listing_descriptions VALUES(2, 1, 'FR', 'premiere reclamation');
INSERT INTO listing_locations VALUES(1, 1, 'canada', 2, 3, 1);
INSERT INTO listing_locations VALUES(2, 1, 'cameroon', 4, 5, 1);
INSERT INTO listing_claims VALUES(1, 1, 2, 1, 'claim 1', 'NEW', now(), now());
INSERT INTO listing_claims VALUES(2, 1, 2, 1, 'claim 2', 'REVIEWED', now(), now());
