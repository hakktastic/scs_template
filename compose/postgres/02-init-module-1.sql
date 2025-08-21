CREATE SCHEMA "module_1";

CREATE USER module1appl PASSWORD 'password';
CREATE USER module1pipeline PASSWORD 'password';

GRANT CONNECT ON DATABASE scs_template TO module1appl, module1pipeline;
GRANT USAGE ON SCHEMA module_1 TO module1appl, module1pipeline;
GRANT USAGE, CREATE ON SCHEMA module_1 TO module1pipeline;

ALTER DEFAULT PRIVILEGES IN SCHEMA module_1 GRANT SELECT, USAGE ON SEQUENCES TO  module1appl, module1pipeline;