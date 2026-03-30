-- необходима для spring-modulith-starter-jpa
CREATE TABLE IF NOT EXISTS event_publication (
                                                 id uuid not null,
                                                 listener_id varchar(512) not null,
                                                 event_type varchar(512) not null,
                                                 serialized_event text not null,
                                                 publication_date timestamp with time zone not null,
                                                 completion_date timestamp with time zone,
                                                 primary key (id)
);