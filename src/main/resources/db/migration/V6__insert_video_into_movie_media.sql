BEGIN;
INSERT INTO movie_media (created_at, media_type, media_url, movie_id)
VALUES (NOW(), 'VIDEO', 'https://www.youtube.com/embed/U2Qp5pL3ovA', 1),  -- Dune: Part Two
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/Idh8n5XuYIA', 2),  -- Deadpool & Wolverine
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/Tg1FesR8X90',
        3),                                                               -- Kingdom of the Planet of the Apes
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/LYV3001u574', 4),  -- Furiosa: A Mad Max Saga
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/m2u6RfmTXt0',
        5),                                                               -- Godzilla x Kong: The New Empire
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/x0XDEhP4MQs', 6),  -- Alien: Romulus
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/4cSkHPW-MPE', 7),  -- Aquaman and the Lost Kingdom
       (NOW(), 'VIDEO', 'https://youtu.be/lV1OOlGwExM', 8),
       (NOW(), 'VIDEO', 'https://youtu.be/I9Y5qYp8ro8', 9), -- Godzilla Minus One
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/CHKn-yDCE2w', 10), -- The Beekeeper
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/lNHRsuRiRYU', 11), -- Track//02
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/uWLNl_KQCAU', 12), -- Bad Boys: Ride or Die
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/FKBN1qAzW3s', 13), -- Venom: The Last Dance
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/biOxRfgF8Rs', 14), -- Anyone But You
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/MV2nYw6gL_w', 15), -- The Substance
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/ZOSw6sx43fA',
        16),                                                              -- Apocalypse Z: The Beginning of the End
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/hWbfohXIdEU', 17), -- Migration
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/eQPeGiCH7A0', 18), -- Wish
       (NOW(), 'VIDEO', 'https://youtu.be/UhWiiDhmBCM', 19), -- Speak No Evil
       (NOW(), 'VIDEO', 'https://www.youtube.com/embed/VUCNBAmse04', 20); -- The Wild Robot
COMMIT;
