
INSERT INTO users (id, email_address)
VALUES (1, 'koko@popom.fr');


INSERT INTO categories (id, code)
VALUES (1, 'shop'), (2, 'place'), (3, 'restaurant');

INSERT INTO listings (id, email_address, user_id, price)
VALUES (1, 'email@email.com', 1, 2.0);

INSERT INTO listing_categories (listing_id, category_id, default_category)
VALUES (1, 1, true),
       (1, 2, false),
       (1, 3, false);
