SELECT setval(
               pg_get_serial_sequence('bookings', 'id'),
               COALESCE((SELECT MAX(id) FROM bookings), 0) + 1,
               false
       );