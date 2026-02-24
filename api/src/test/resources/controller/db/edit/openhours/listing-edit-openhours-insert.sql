INSERT INTO users VALUES (1, 'mario@balotelli.it');

INSERT INTO listings (id, email_address, user_id, price)
VALUES (1, 'koko@popom.fr', 1, 19.0);

INSERT INTO listing_open_hours (id, listing_id, opened_day, closed, opening_hour, closing_hour)
VALUES (2, 1, 'MONDAY', false, '08:00', '17:00'),
       (6, 1, 'FRIDAY', false, '08:00', '17:00'),
       (5, 1, 'THURSDAY', false, '08:00', '17:00'),
       (4, 1, 'WEDNESDAY', false, '08:00', '17:00'),
       (7, 1, 'SATURDAY', false, '08:00', '17:00'),
       (1, 1, 'SUNDAY', true, '', ''),
       (3, 1, 'TUESDAY', false, '08:00', '17:00');