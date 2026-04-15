CREATE TABLE IF NOT EXISTS persons
(
    name text NOT NULL,
    surname text NOT NULL,
    age int2 NOT NULL,
    phone_number text NOT NULL,
    city_of_living text NOT NULL,

    PRIMARY KEY (name, surname, age)
);

INSERT INTO persons (name, surname, age, phone_number, city_of_living) VALUES
                                                                           ('Ivan',     'Petrov',    25, '+7-900-111-22-33', 'Novosibirsk'),
                                                                           ('Maria',    'Ivanova',   30, '+7-900-222-33-44', 'Moscow'),
                                                                           ('Alexey',   'Sidorov',   22, '+7-900-333-44-55', 'Novosibirsk'),
                                                                           ('Olga',     'Kozlova',   35, '+7-900-444-55-66', 'Saint Petersburg'),
                                                                           ('Dmitry',   'Novikov',   28, '+7-900-555-66-77', 'Novosibirsk'),
                                                                           ('Elena',    'Morozova',  40, '+7-900-666-77-88', 'Kazan'),
                                                                           ('Sergey',   'Volkov',    19, '+7-900-777-88-99', 'Moscow'),
                                                                           ('Natalia',  'Sokolova',  33, '+7-900-888-99-00', 'Novosibirsk')
ON CONFLICT DO NOTHING;