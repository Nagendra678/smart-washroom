INSERT INTO WASHROOM (id, name, location) VALUES (1, 'Floor1-Male', 'Building A');

-- SensorReading uses TIMESTAMP; H2 accepts ISO format for TIMESTAMP
INSERT INTO SENSOR_READING (id, washroom_id, timestamp, occupied, humidity, odor_level, temperature) VALUES
(1, 1, CURRENT_TIMESTAMP, TRUE, 65.5, 6.2, 27.0);
