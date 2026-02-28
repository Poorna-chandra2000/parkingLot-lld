-- ============================================================
--  Smart Parking Lot — Database Schema
-- ============================================================

-- ------------------------------------------------------------
-- 1. floors
--    One parking lot HAS MANY floors  (1 : N)
-- ------------------------------------------------------------
CREATE TABLE floors (
    floor_no    INT          PRIMARY KEY,
    spot_count  INT          NOT NULL
);

-- ------------------------------------------------------------
-- 2. parking_spots
--    One floor HAS MANY spots         (1 : N)
-- ------------------------------------------------------------
CREATE TABLE parking_spots (
    id          INT          PRIMARY KEY AUTO_INCREMENT,
    floor_no    INT          NOT NULL,
    is_free     BOOLEAN      NOT NULL DEFAULT TRUE,
    FOREIGN KEY (floor_no) REFERENCES floors(floor_no)
);

-- ------------------------------------------------------------
-- 3. vehicles
--    One vehicle CAN HAVE MANY tickets over time  (1 : N)
-- ------------------------------------------------------------
CREATE TABLE vehicles (
    id           INT          PRIMARY KEY AUTO_INCREMENT,
    number       INT          NOT NULL UNIQUE,
    vehicle_type VARCHAR(10)  NOT NULL    -- 'car', 'bike'
);

-- ------------------------------------------------------------
-- 4. tickets  (parking transaction — the core join table)
--    One vehicle  → MANY tickets     (1 : N)
--    One spot     → MANY tickets     (1 : N)  (different times)
--    One ticket   → ONE vehicle      (N : 1)
--    One ticket   → ONE spot         (N : 1)
-- ------------------------------------------------------------
CREATE TABLE tickets (
    ticket_id    VARCHAR(100) PRIMARY KEY,
    vehicle_id   INT          NOT NULL,
    spot_id      INT          NOT NULL,
    entry_time   BIGINT       NOT NULL,
    exit_time    BIGINT,                  -- NULL until vehicle exits
    duration_ms  BIGINT,                  -- NULL until vehicle exits
    fee          DECIMAL(10,2),           -- NULL until vehicle exits
    payment_mode VARCHAR(10),             -- 'cash', 'upi', 'card'
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(id),
    FOREIGN KEY (spot_id)    REFERENCES parking_spots(id)
);

-- ============================================================
--  Cardinality Summary
-- ============================================================
--
--  floors        1 ──< parking_spots      (one floor has many spots)
--  parking_spots 1 ──< tickets            (one spot has many tickets over time)
--  vehicles      1 ──< tickets            (one vehicle has many visits)
--
--  tickets is the central fact table joining vehicles + spots
--
-- ============================================================

-- Sample indexes for performance
CREATE INDEX idx_tickets_vehicle  ON tickets(vehicle_id);
CREATE INDEX idx_tickets_spot     ON tickets(spot_id);
CREATE INDEX idx_spots_floor      ON parking_spots(floor_no);
CREATE INDEX idx_spots_is_free    ON parking_spots(is_free);
