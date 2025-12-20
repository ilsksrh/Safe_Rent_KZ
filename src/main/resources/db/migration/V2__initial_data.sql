insert into t_amenity (name) values
('wi-fi'),
('парковка'),
('лифт'),
('мебель'),
('кондиционер'),
('балкон'),
('охрана'),
('детская площадка'),
('кинотеатр'),
('караоке'),
('клуб'),
('тренажёрный зал'),
('бассейн'),
('сауна');

-- сдающие
insert into t_landlord (name, phone, email, rating, total_properties) values
('анатолий сергеевич ким', '+77072002005', 'anatoliy.kim@gmail.com', 4.8, 3),
('мария александровна иванова', '+77051234567', 'maria.ivanova@mail.kz', 4.9, 5),
('бекзат нурланович сарсенов', '+77081234568', 'bekzat.sarsenov@gmail.com', 4.6, 2),
('айгуль жумабаевна тлеубаева', '+77091234569', 'aigul.tleubaeva@outlook.com', 5.0, 4);

-- квартиры
insert into t_property (title, description, price, deposit, address, city, rooms, floor, total_floors, area, available, landlord_id) values
('1-комнатная в бостандыкском районе', 'новая квартира с красивым видом на город', 700000, 300000, 'ул. жарокова 75', 'алматы', 1, 7, 8, 40.0, true, 3),
('2-комнатная в алмалинском районе', 'уютная квартира недалеко от арбата', 400000, 400000, 'ул. панфилова 45', 'алматы', 2, 4, 5, 58.0, true, 4),
('2-комнатная в центре алматы', 'светлая квартира с ремонтом, рядом метро', 450000, 450000, 'ул. абая 10', 'алматы', 2, 5, 9, 65.5, true, 1),
('1-комнатная студия на аль-фараби', 'современный ремонт, вид на горы', 350000, 350000, 'пр. аль-фараби 21', 'алматы', 1, 12, 16, 45.0, true, 2),
('3-комнатная для семьи', 'большая квартира рядом со школой', 600000, 600000, 'ул. достык 85', 'алматы', 3, 3, 5, 90.0, true, 3),
('студия в новом жк', 'с мебелью и техникой', 380000, 380000, 'ул. навой 208', 'алматы', 1, 6, 12, 42.0, true, 1),
('4-комнатная с видом на горы', 'пентхаус премиум-класса', 850000, 850000, 'пр. назарбаева 50', 'алматы', 4, 15, 15, 150.0, true, 2);

-- связи квартир с удобствами
insert into t_property_amenities (property_id, amenity_id) values
(1, 5), (1, 4), (1, 11),  -- жарокова 75: кондиционер, мебель, клуб
(2, 13), (2, 14), (2, 11), -- панфилова 45: бассейн, сауна, клуб
(3, 1), (3, 2), (3, 3), (3, 4), (3, 5),
(4, 1), (4, 3), (4, 5), (4, 6),
(5, 1), (5, 2), (5, 4), (5, 7), (5, 8),
(6, 1), (6, 3), (6, 4), (6, 5),
(7, 1), (7, 2), (7, 3), (7, 5), (7, 6), (7, 13), (7, 14);


insert into t_permission (name) values
                                    ('ROLE_USER'),
                                    ('ROLE_ADMIN');


-- пароль: admin1234
insert into t_user (email, password) values
    ('admin@example.com', '$2a$12$vQ3zfgeCHsG.P1SGuLsahelVlkwLWl3kE4ag.x4YZ5f6BQ5ccjv6O');

-- даём админу обе роли
insert into t_user_permissions (user_id, permission_id)
select u.id, p.id
from t_user u, t_permission p
where u.email = 'admin@example.com'
  and p.name in ('ROLE_USER', 'ROLE_ADMIN');

-- пароль: user1234
insert into t_user (email, password) values
    ('user@example.com', '$2a$12$zZ8A26klrT4.xpY86NzI1Oxn3iY4LhawGmVzWabZShISQw5M2ps8q');

insert into t_user_permissions (user_id, permission_id)
select u.id, p.id
from t_user u, t_permission p
where u.email = 'user@example.com'
and p.name = 'ROLE_USER';