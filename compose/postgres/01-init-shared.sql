CREATE SCHEMA "scs_shared";

CREATE USER pipeline PASSWORD 'password';
CREATE USER auditor PASSWORD 'password';
CREATE USER readonly PASSWORD 'password';

GRANT CONNECT ON DATABASE scs_template TO readonly, pipeline, auditor;
GRANT USAGE, CREATE ON SCHEMA scs_shared TO auditor;

ALTER DEFAULT PRIVILEGES IN SCHEMA scs_shared GRANT SELECT, USAGE ON SEQUENCES TO  auditor;