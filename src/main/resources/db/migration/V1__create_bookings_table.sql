CREATE TABLE bookings (
                          id              UUID PRIMARY KEY,
                          availability_id UUID NOT NULL,
                          note            TEXT,
                          detail          JSONB,
                          status          VARCHAR(20) NOT NULL,
                          reason          VARCHAR(50),
                          created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                          updated_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_bookings_availability ON bookings(availability_id);
CREATE INDEX idx_bookings_status ON bookings(status);