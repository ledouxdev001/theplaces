INSERT INTO categories VALUES(1, 'icon1', 'M1', null, true, false);
INSERT INTO categories VALUES(2, 'icon2', 'L1', null, true, false);
INSERT INTO category_descriptions VALUES(1, 1, 'FR', 'mario', 'mario', 'url1', 'key1, anotherkey1', 'description1');
INSERT INTO category_descriptions VALUES(2, 1, 'EN', 'toad', 'toad', 'url11', 'key11, anotherkey11', 'description11');
INSERT INTO category_descriptions VALUES(3, 2, 'FR', 'luna', 'luna', 'url2', 'ke2, anotherkey2', 'description2');
INSERT INTO category_descriptions VALUES(4, 2, 'EN', 'luigi', 'luigi', 'url22', 'ke22, anotherkey22', 'description22');

INSERT INTO listings(id) VALUES(1);
INSERT INTO listings(id) VALUES(2);
INSERT INTO listings(id) VALUES(3);
INSERT INTO listing_categories VALUES(1, 1);
INSERT INTO listing_categories VALUES(2, 1);
INSERT INTO listing_categories VALUES(1, 2);
