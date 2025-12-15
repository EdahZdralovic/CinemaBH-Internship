BEGIN;
TRUNCATE TABLE movie_media RESTART IDENTITY CASCADE;
INSERT INTO movie_media (created_at, media_type, media_url, movie_id)
VALUES (NOW(), 'VIDEO', 'https://www.youtube.com/embed/U2Qp5pL3ovA', 1),  -- Dune: Part Two (tmdbId=693134)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/Idh8n5XuYIA', 2),  -- Deadpool & Wolverine (tmdbId=533535)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/Tg1FesR8X90',
        3),                                                               -- Kingdom of the Planet of the Apes (tmdbId=653346)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/LYV3001u574', 4),  -- Furiosa: A Mad Max Saga (tmdbId=786892)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/m2u6RfmTXt0',
        5),                                                               -- Godzilla x Kong: The New Empire (tmdbId=823464)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/x0XDEhP4MQs', 6),  -- Alien: Romulus (tmdbId=945961)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/4cSkHPW-MPE', 7),  -- Aquaman and the Lost Kingdom (tmdbId=572802)
       (NOW(), 'VIDEO', 'https://youtu.be/lV1OOlGwExM', 8),               -- Godzilla Minus One (tmdbId=940721)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/CHKn-yDCE2w', 10), -- The Beekeeper (tmdbId=866398)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/lNHRsuRiRYU', 11), -- Track//02 (tmdbId=873964)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/uWLNl_KQCAU', 12), -- Bad Boys: Ride or Die (tmdbId=573435)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/FKBN1qAzW3s', 13), -- Venom: The Last Dance (tmdbId=912649)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/biOxRfgF8Rs', 14), -- Anyone But You (tmdbId=1072790)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/MV2nYw6gL_w', 15), -- The Substance (tmdbId=993710)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/ZOSw6sx43fA',
        16),                                                              -- Apocalypse Z: The Beginning of the End (tmdbId=1118031)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/hWbfohXIdEU', 17), -- Migration (tmdbId=940551)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/eQPeGiCH7A0', 18), -- Wish (tmdbId=1022796)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/hHmA-Tg4Juo', 19), -- Speak No Evil (tmdbId=969492)
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/VUCNBAmse04', 20); -- The Wild Robot (tmdbId=1184918)
COMMIT;
