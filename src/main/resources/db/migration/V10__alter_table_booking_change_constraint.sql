ALTER TABLE bookings
    ADD COLUMN payment_until TIMESTAMP NULL;

ALTER TABLE bookings
DROP CONSTRAINT IF EXISTS bookings_status_check;

ALTER TABLE bookings
    ADD CONSTRAINT bookings_status_check
        CHECK (status IN ('RESERVED', 'PAID','CANCELED', 'EXPIRED'));
