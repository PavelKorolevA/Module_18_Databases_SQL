INSERT INTO artist (ArtistId, Name) VALUES
    (2, 'Accept'), (11, 'Black Label Society'), (12, 'Demo author');
INSERT INTO album (AlbumId, Title, ArtistId) VALUES
    (2, 'Balls to the Wall', 2), (3, 'Restless and Wild', 2),
    (14, 'Live, Disc 1', 11), (15, 'Live, Disc 2', 11);
INSERT INTO car (id, mark) VALUES (1, 'BMW'), (2, 'Toyota'), (3, 'BMW'), (4, 'Ford');
INSERT INTO employee (id, name, id_car) VALUES
    (1, 'Анна', 1), (2, 'Илья', 2), (3, 'Софья', NULL), (4, 'Денис', 3);
