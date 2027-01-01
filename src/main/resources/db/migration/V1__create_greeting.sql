create table greeting (
    id bigint generated always as identity primary key,
    name varchar(100) not null
);
