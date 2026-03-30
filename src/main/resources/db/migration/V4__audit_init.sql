create schema if not exists audit;

create table audit.audit_log_entry (
                                       id bigserial primary key,
                                       event_id varchar(36) not null ,
                                       event_type varchar(100) not null,
                                       entity_type varchar(100) not null,
                                       entity_id varchar(100) not null,
                                       actor varchar(100) not null,
                                       details varchar(255),
                                       created_at timestamptz not null default now(),

    CONSTRAINT uk_audit_log_entry_event_id UNIQUE (event_id)
);