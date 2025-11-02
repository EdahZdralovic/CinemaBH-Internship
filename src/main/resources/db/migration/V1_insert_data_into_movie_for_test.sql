INSERT INTO movie (
    title, language, synopsis, duration, cover_image_url,
    projection_start, projection_end, pg_rating, imbd_rating, rotten_tometos_rating
) VALUES
      ('Napoleon', 'English', 'Historical epic about Napoleon Bonaparte.', 157, '/assets/images/mock_up_picture.jpg',
       '2025-11-01', '2025-12-15', 'PG_13', 7.9, 8.1),

      ('Avatar', 'English', 'A visually stunning sci-fi adventure on Pandora.', 162, '/assets/images/mock_up_picture.jpg',
       '2025-10-20', '2025-12-01', 'PG_13', 8.5, 9.0),

      ('Oppenheimer', 'English', 'Story of J. Robert Oppenheimer and the atomic bomb.', 180, '/assets/images/mock_up_picture.jpg',
       '2025-11-10', '2025-12-30', 'R', 8.9, 9.2),

      ('Dune Part Two', 'English', 'Continuation of Paul Atreides’ journey on Arrakis.', 166, '/assets/images/mock_up_picture.jpg',
       '2025-09-25', '2025-12-05', 'PG_13', 8.3, 8.8),

      ('The Batman', 'English', 'A dark detective story featuring Gotham’s vigilante.', 176, '/assets/images/mock_up_picture.jpg',
       '2025-11-05', '2025-12-25', 'PG_13', 8.1, 8.4);
