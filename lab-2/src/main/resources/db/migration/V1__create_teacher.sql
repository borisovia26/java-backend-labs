
CREATE TABLE teacher (
                         id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         name VARCHAR(255) NOT NULL,
                         experience_years INTEGER NOT NULL CHECK (experience_years >= 0)
);
