INSERT INTO users (id, first_name, last_name, email_address, hash_password, language, enabled, deleted)
		  VALUES (1, 'luigi', 'Kart', 'luigi.kart@hogoplaces.com', 'luigi', 'EN', true, false);

INSERT INTO listings(id,email_address,all_time_opened,price,creation_date,last_modification_date,enabled,deleted, user_id) VALUES(1,'koko@popom.fr', false, 2.4, now(), now(), true, false, 1);

INSERT INTO features(id, icon, label_en, label_fr) VALUES('accept_bank', 'la la-cc-mastercard', 'Accepts Bank Cards', 'Accepte les cartes bancaires');
INSERT INTO features(id, icon, label_en, label_fr) VALUES('parking_bicycle', 'la la-bicycle', 'Bicycle Parking', 'Stationnement pour vélos');
INSERT INTO features(id, icon, label_en, label_fr) VALUES('accept_wheel_chair', 'la la-wheelchair', 'Wheel Chair', 'Fauteuil Roulant');
INSERT INTO features(id, icon, label_en, label_fr) VALUES('internet', 'la la-wifi', 'Internet', 'Internet');
INSERT INTO features(id, icon, label_en, label_fr) VALUES('travel_booking', 'la la-bus', 'Travel Booking', 'Réservation de voyage');

INSERT INTO listing_features(id, listing_id, feature_id) VALUES(1, 1, 'accept_bank');
INSERT INTO listing_features(id, listing_id, feature_id) VALUES(2, 1, 'internet');
select nextval('listing_features_id_sequence');
select nextval('listing_features_id_sequence');