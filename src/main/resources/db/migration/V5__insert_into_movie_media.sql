BEGIN;


TRUNCATE TABLE movie_media RESTART IDENTITY CASCADE;


INSERT INTO movie_media (created_at, media_type, media_url, movie_id)
VALUES (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/xOMo8BRK7PfcJv9JCnx7s5hj0PX.jpg', 1),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/87IVlclAfWL6mdicU1DDuxdwXwe.jpg', 1),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/eZ239CUp1d6OryZEBPnO2n87gMG.jpg', 1),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/uhUO7vQQKvCTfQWubOt5MAKokbL.jpg', 1),

-- one battle ather another id :  9
       (NOW(), 'PHOTO', 'https://discussingfilm.net/wp-content/uploads/2025/09/Leonardo-DiCaprio-One-Battle-After-1024x576.jpg.webp', 9),
       (NOW(), 'PHOTO', 'https://www.ruthlessreviews.com/wp-content/uploads/2025/09/sean-penn-1024x480.jpg', 9),
       (NOW(), 'PHOTO', 'https://miro.medium.com/1*7fYEqiWvwR8EDKcrX9ofHA.jpeg', 9),
       (NOW(), 'PHOTO', 'https://static0.srcdn.com/wordpress/wp-content/uploads/2025/09/one-battle-after-another-pta-movie-5.jpg?q=70&fit=crop&w=825&dpr=1', 9),

-- Kingdom of the Planet of the Apes (movie_id = 3)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/fqv8v6AycXKsivp1T5yKtLbGXce.jpg', 3),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/iHYh4cdO8ylA3W0dUxTDVdyJ5G9.jpg', 3),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/fypydCipcWDKDTTCoPucBsdGYXW.jpg', 3),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/wMPb9uQjeE6CJ2fJQlYzyhvA1HN.jpg', 3),

-- Furiosa: A Mad Max Saga (movie_id = 4)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/1sh2S5J7bTPu6LuOgS9gamkGs2J.jpg', 4),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/q8IEFmEGGSGmAWfwRs23XDwdFN4.jpg', 4),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/g2QDxkiMFtYcpnXbmLp3ywhNUBZ.jpg', 4),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/84j84SdeQRJqeNnqkKKExeiUAgW.jpg', 4),

-- Godzilla x Kong: The New Empire (movie_id = 5)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/j3Z3XktmWB1VhsS8iXNcrR86PXi.jpg', 5),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/xRd1eJIDe7JHO5u4gtEYwGn5wtf.jpg', 5),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/xf1rEQRi9pZxoN8HfggVnhjOaBb.jpg', 5),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/sR0SpCrXamlIkYMdfz83sFn5JS6.jpg', 5),

-- Alien: Romulus (movie_id = 6)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/9SSEUrSqhljBMzRe4aBTh17rUaC.jpg', 6),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/iYqSQaWDttQIQzsxg9xHyg0bttG.jpg', 6),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/6vn6K9oX82i6E86ZiHVxqVEMQqP.jpg', 6),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/hgWY0fXfh8UgUcjL4HEPRj1gOED.jpg', 6),

-- Aquaman and the Lost Kingdom (movie_id = 7)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/3zP1aFWym9sfEDAiiGvpCXI3vcH.jpg', 7),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/bckxSN9ueOgm0gJpVJmPQrecWul.jpg', 7),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/jJcTWiMnGBgcDDS9ReW8TKJTZUy.jpg', 7),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/cnqwv5Uz3UW5f086IWbQKr3ksJr.jpg', 7),

-- Godzilla Minus One (movie_id = 8)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/fY3lD0jM5AoHJMunjGWqJ0hRteI.jpg', 8),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/bWIIWhnaoWx3FTVXv6GkYDv3djL.jpg', 8),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/pu6twJJq87vzYvtu0OftcN0AkNU.jpg', 8),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/x0kI3Tbaqe6OqHXrOJDJ4c4SycM.jpg', 8),

       -- my secret santa  (movie_id = 2)
       (NOW(), 'PHOTO', 'https://media.themoviedb.org/t/p/w533_and_h300_face/bXZcSDQoyXlzzUw9qxjZjiUSYov.jpg', 2),
       (NOW(), 'PHOTO',
        'https://m.media-amazon.com/images/M/MV5BNTRkMTMyNGEtODg0NC00NjE3LWI5YTEtNWY4MmYyNmZiYmY3XkEyXkFqcGc@._V1_.jpg',
        2),
       (NOW(), 'PHOTO',
        'https://m.media-amazon.com/images/M/MV5BOGU0YzFjYjYtMDVmZS00M2Y1LTk3MDEtMWIxMDcxODg3ZGZkXkEyXkFqcGc@._V1_.jpg',
        2),
       (NOW(), 'PHOTO', 'https://metadata-static.plex.tv/extras/iva/885488/66b5d96a0db91458d5d129de53af6907.jpg', 2),

-- The Beekeeper (movie_id = 10)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/4MCKNAc6AbWjEsM2h9Xc29owo4z.jpg', 10),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/tL8fzn7JaBzRJKsE1W6GrVxmMQj.jpg', 10),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/f0ACHVpV707zqu4etZrXnWNdSgL.jpg', 10),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/33dpR3rGKhzrdtciwQiMFbH9Nqn.jpg', 10),

       -- PAVILJON (movie_id = 11)
       (NOW(), 'PHOTO', 'https://www.zenicablog.com/wp-content/uploads/2025/09/paviljon-3-990x501.jpg', 11),
       (NOW(), 'PHOTO', 'https://img.24sata.hr/YNOBn064On-l64n8sGFoQgUQ_Hw=/1280x720/smart/media/images/2025-38/paviljon-07-1-1536x726-1.jpg', 11),
       (NOW(), 'PHOTO', 'https://static.klix.ba/media/images/vijesti/250925018.2_xl.jpg?v=1758780645', 11),
       (NOW(), 'PHOTO', 'https://havc.hr/img/newsItem/image/vylajm7603p1n4w105j12lci0pd.jpg', 11),

-- Bad Boys: Ride or Die (movie_id = 12)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/gRApXuxWmO2forYTuTmcz5RaNUV.jpg', 12),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/JtN7Q03S3oq7A4KZ7Z3I7m3osP.jpg', 12),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/ga4OLm4qLxPqKLMzjJlqHxVjst3.jpg', 12),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/tncbMvfV0V07UZozXdBEq4Wu9HH.jpg', 12),

-- Venom: The Last Dance (movie_id = 13)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/3V4kLQg0kSqPLctI5ziYWabAZYF.jpg', 13),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/3sh2UA2Q2l7fihgoj1LhFFPTlIM.jpg', 13),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/vZG7PrX9HmdgL5qfZRjhJsFYEIA.jpg', 13),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/cTaMVWnTwHiyWbJIAYxRRkPSfQO.jpg', 13),

-- Anyone But You (movie_id = 14)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/kWyQh9fCrgcMfhqZmqtp89Q0TrT.jpg', 14),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/nTPFkLUARmo1bYHfkfdNpRKgEOs.jpg', 14),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/1PkBhxXdEejw8c5BC7T3cN7jz9g.jpg', 14),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/hXvx5YJbexKxsVD1NTEARObSnt2.jpg', 14),

-- The Substance (movie_id = 15)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/xZm5YUNY3PlYD1Q4k7X8zd2V4AK.jpg', 15),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/px0YfXxWKclI0PVM79fOV6Kh2As.jpg', 15),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/mkxGpqh4yOYqtENv01IrDcesFRf.jpg', 15),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/tqXEXZDiX0xBmQe32fT7CrwRqxK.jpg', 15),

       -- Apocalypse Z: The Beginning of the End -- id 16
       (NOW(), 'PHOTO', 'https://media.themoviedb.org/t/p/w780/lTYGtgDRygku7iiFLWyiEc4wLzz.jpg', 16),
       (NOW(), 'PHOTO',
        'https://i0.wp.com/bloody-disgusting.com/wp-content/uploads/2024/11/apocalypse-z-screenshot-e1732259587554-1024x594.png?resize=740%2C429&ssl=1',
        16),
       (NOW(), 'PHOTO',
        'https://i0.wp.com/bloody-disgusting.com/wp-content/uploads/2024/11/apocalypse-z-2.jpg?resize=740%2C494&ssl=1',
        16),
       (NOW(), 'PHOTO', 'https://images.justwatch.com/backdrop/321986224/s640/apocalypse-z-el-principio-del-fin', 16),

-- Migration (movie_id = 17)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/ptz5ETMxDoRRiE69BVuIxJzyTEO.jpg', 17),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/2KGxQFV9Wp1MshPBf8BuqWUgVAz.jpg', 17),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/gzTeoMMNEGeuRio1rLCzgvjzMO3.jpg', 17),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/9b9GCFpdttINBHfr0TgeXmxiqwf.jpg', 17),

-- Wish (movie_id = 18)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/mEcCz4Nzw57wJIXo6g69q9NUQih.jpg', 18),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/ehumsuIBbgAe1hg343oszCLrAfI.jpg', 18),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/oAyLXmFrrEb78teiiTJPy9eVl09.jpg', 18),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/mKmyp4apmgx9U2merll0jih2Pgi.jpg', 18),

-- Speak No Evil (movie_id = 19)
       (NOW(), 'PHOTO', 'https://i0.wp.com/bloody-disgusting.com/wp-content/uploads/2024/10/SPeak-No-Evil-Drill.png?fit=1605%2C796&ssl=1', 19),
       (NOW(), 'PHOTO', 'https://www.joblo.com/wp-content/uploads/2023/07/the-good-nurse.jpg', 19),
       (NOW(), 'PHOTO', 'https://static0.srcdn.com/wordpress/wp-content/uploads/2024/04/speak-no-evil-_-official-trailer-2-29-screenshot.jpg', 19),
       (NOW(), 'PHOTO', 'https://media-cldnry.s-nbcnews.com/image/upload/t_social_share_1024x512_center,f_auto,q_auto:best/rockcms/2024-09/james-mcavoy-speak-no-evil-zz-240912-6d38ec.jpg', 19),

-- The Wild Robot (movie_id = 20)
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/v9acaWVVFdZT5yAU7J2QjwfhXyD.jpg', 20),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/62zw627mH74rng9zc4tFfaR54KW.jpg', 20),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/eK8HiCLv4zo6iZ0NbjZnmD9LZkd.jpg', 20),
       (NOW(), 'PHOTO', 'https://image.tmdb.org/t/p/w1280/1pmXyN3sKeYoUhu5VBZiDU4BX21.jpg', 20);

COMMIT;






