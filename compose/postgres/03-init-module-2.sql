CREATE SCHEMA "module_2";

CREATE USER module2appl PASSWORD 'password';
CREATE USER module2pipeline PASSWORD 'password';

GRANT CONNECT ON DATABASE scs_template TO module2appl, module2pipeline;
GRANT USAGE ON SCHEMA module_2 TO module2appl, module2pipeline;
GRANT USAGE, CREATE ON SCHEMA module_2 TO module2pipeline;

ALTER DEFAULT PRIVILEGES IN SCHEMA module_2 GRANT SELECT, USAGE ON SEQUENCES TO module2appl,
module2pipeline;