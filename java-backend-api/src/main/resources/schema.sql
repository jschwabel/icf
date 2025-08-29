CREATE TABLE clinical_trial (
    nct_id varchar(200),
    official_title varchar(4000),
    phase varchar(50),
    primary_completion_date date,
    PRIMARY KEY ( nct_id )
);