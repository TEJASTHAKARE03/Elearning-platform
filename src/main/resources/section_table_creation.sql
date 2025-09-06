-- auto-generated definition
create table section_tbl (
    id integer primary key,
    name varchar(255),
    "order" integer,
    couse_id integer,
    constraint fk_section_course
        foreign key (couse_id)
        references course_tbl (id)
);

create sequence section_tbl_seq
    increment by 50;

alter sequence section_tbl_seq owner to postgres;

-- Set the sequence as the default for the id column (optional)
-- ALTER TABLE section_tbl ALTER COLUMN id SET DEFAULT nextval('section_tbl_seq');
