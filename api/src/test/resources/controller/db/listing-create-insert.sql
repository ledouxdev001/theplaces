INSERT INTO users (id, email_address)
VALUES (1, 'email@email.com');

INSERT INTO categories (id, code, visible)
VALUES (1, 'code33', true),
       (2, 'code44', false);

INSERT INTO countries (id)
VALUES ('cameroon'),
       ('germany');

INSERT INTO states (id, country_id, enabled)
VALUES (1, 'cameroon', true),
       (2, 'cameroon', true);

INSERT INTO cities (id, state_id, enabled)
VALUES (1, 1, true),
       (2, 2, true);

INSERT INTO features(id) VALUES('accept_bank');
INSERT INTO features(id) VALUES('parking_bicycle');
INSERT INTO features(id) VALUES('accept_wheel_chair');
INSERT INTO features(id) VALUES('internet');
INSERT INTO features(id) VALUES('parking_car');
INSERT INTO features(id) VALUES('security_camera');
INSERT INTO features(id) VALUES('bus_coverage');
INSERT INTO features(id) VALUES('shopping');
INSERT INTO features(id) VALUES('travel_booking');

INSERT INTO social_medias(id) VALUES('facebook');
INSERT INTO social_medias(id) VALUES('twitter');
INSERT INTO social_medias(id) VALUES('instagram');
INSERT INTO social_medias(id) VALUES('youtube');
INSERT INTO social_medias(id) VALUES('linkedIn');
INSERT INTO social_medias(id) VALUES('tiktok');

INSERT INTO currencies (id, name, code, symbol)
VALUES ('950', 'DOLLAR US', 'US_DOL', '$'),
       ('952', 'DOLLAR CAN', 'CA_DOL', '$$');