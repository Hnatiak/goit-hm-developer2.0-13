INSERT INTO client(name) VALUES
('John Doe'),
('Alice'),
('Bob'),
('Charlie'),
('David'),
('Eve'),
('Frank'),
('Grace'),
('Hank'),
('Ivy');

INSERT INTO planet(id, name) VALUES
('EARTH', 'Earth'),
('MARS', 'Mars'),
('VENUS', 'Venus'),
('JUPITER', 'Jupiter'),
('SATURN', 'Saturn');

INSERT INTO ticket(created_at, client_id, from_planet_id, to_planet_id) VALUES
(CURRENT_TIMESTAMP, 1, 'EARTH', 'MARS'),
(CURRENT_TIMESTAMP, 2, 'MARS', 'VENUS'),
(CURRENT_TIMESTAMP, 3, 'VENUS', 'EARTH'),
(CURRENT_TIMESTAMP, 4, 'EARTH', 'JUPITER'),
(CURRENT_TIMESTAMP, 5, 'SATURN', 'EARTH'),
(CURRENT_TIMESTAMP, 6, 'EARTH', 'VENUS'),
(CURRENT_TIMESTAMP, 7, 'MARS', 'SATURN'),
(CURRENT_TIMESTAMP, 8, 'VENUS', 'MARS'),
(CURRENT_TIMESTAMP, 9, 'JUPITER', 'EARTH'),
(CURRENT_TIMESTAMP, 10, 'EARTH', 'SATURN');