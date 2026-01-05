DELETE FROM tickets t
    USING seats s
WHERE t.seat_id = s.id
  AND s.hall_id BETWEEN 1 AND 14;

DELETE FROM seats WHERE hall_id BETWEEN 1 AND 14;

DO $$
DECLARE
h INT;
  r TEXT;
  c INT;
rows TEXT[] := ARRAY['A','B','C','D','E','F'];
BEGIN
FOR h IN 1..14 LOOP
    FOREACH r IN ARRAY rows LOOP
      FOR c IN 1..8 LOOP
        INSERT INTO seats (
          seat_row,
          seat_column,
          hall_id,
          type_id,
          created_at,
          updated_at
        )
        VALUES (
          r,
          c,
          h,
          1,
          NOW(),
          NOW()
        );
END LOOP;
END LOOP;
END LOOP;
END $$;



DO $$
DECLARE
h INT;
  r TEXT;
  c INT;
rows TEXT[] := ARRAY['G','H'];
BEGIN
FOR h IN 1..14 LOOP
    FOREACH r IN ARRAY rows LOOP
      FOR c IN 1..8 LOOP
        INSERT INTO seats (
          seat_row,
          seat_column,
          hall_id,
          type_id,
          created_at,
          updated_at
        )
        VALUES (
          r,
          c,
          h,
          2,
          NOW(),
          NOW()
        );
END LOOP;
END LOOP;
END LOOP;
END $$;

DO $$
DECLARE
h INT;
  c INT;
BEGIN
FOR h IN 1..14 LOOP
    FOR c IN 1..4 LOOP
      INSERT INTO seats (
        seat_row,
        seat_column,
        hall_id,
        type_id,
        created_at,
        updated_at
      )
      VALUES (
        'I',
        c,
        h,
        3,
        NOW(),
        NOW()
      );
END LOOP;
END LOOP;
END $$;