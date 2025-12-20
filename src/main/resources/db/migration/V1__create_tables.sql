create table t_amenity (
    id serial primary key,
    name varchar(255) not null unique
);

create table t_landlord (
    id serial primary key,
    name varchar(255),
    phone varchar(20) not null unique,
    email varchar(255) not null unique,
    rating double precision,
    total_properties integer
);

create table t_property (
    id serial primary key,
    title varchar(255),
    description text,
    price decimal(19,2),
    deposit decimal(19,2),
    address varchar(255) not null unique,
    city varchar(100),
    rooms integer,
    floor integer,
    total_floors integer,
    area double precision,
    available boolean,
    landlord_id bigint references t_landlord(id)
);

create table t_property_amenities (
    property_id bigint references t_property(id),
    amenity_id bigint references t_amenity(id),
    primary key (property_id, amenity_id)
);