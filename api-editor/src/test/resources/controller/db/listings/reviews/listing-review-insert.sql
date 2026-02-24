INSERT INTO users (id, email_address) VALUES (4, 'email@email.com');

INSERT INTO listings(id) VALUES(1);
INSERT INTO listings(id) VALUES(2);

INSERT INTO listing_reviews(id, author_id, message, rating, deleted, listing_id, status) VALUES(2, 4, 'Merci a la prochaine', 3, false, 1, 'ONLINE');
INSERT INTO listing_reviews(id, author_id, message, rating, deleted, listing_id, status) VALUES(3, 4, 'Review 2', 5, true, 1, 'ONLINE');
INSERT INTO listing_reviews(id, author_id, message, rating, deleted, listing_id, status) VALUES(4, 4, 'Merci a la prochaine', 3, false, 1, 'ONLINE');
