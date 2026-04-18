-- Таблица владельцев
CREATE TABLE owners (
                        id SERIAL PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        phone VARCHAR(20) NOT NULL
);

-- Таблица котов
CREATE TABLE cats (
                      id SERIAL PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      color VARCHAR(50) NOT NULL,
                      age INT NOT NULL,
                      tail_length DOUBLE PRECISION NOT NULL,
                      owner_id INT REFERENCES owners(id) ON DELETE CASCADE
);
