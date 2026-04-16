CREATE TABLE IF NOT EXISTS persons
(
    name text NOT NULL,
    surname text NOT NULL,
    age int2 NOT NULL,
    phone_number text NOT NULL,
    city_of_living text NOT NULL,

    PRIMARY KEY (name, surname, age)
);