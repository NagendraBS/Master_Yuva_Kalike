\getenv catalog_password CATALOG_DB_PASSWORD
\getenv orders_password ORDERS_DB_PASSWORD
\getenv payments_password PAYMENTS_DB_PASSWORD
\getenv keycloak_password KEYCLOAK_DB_PASSWORD

CREATE ROLE catalog LOGIN PASSWORD :'catalog_password';
CREATE ROLE orders LOGIN PASSWORD :'orders_password';
CREATE ROLE payments LOGIN PASSWORD :'payments_password';
CREATE ROLE keycloak LOGIN PASSWORD :'keycloak_password';

CREATE DATABASE catalog OWNER catalog;
CREATE DATABASE orders OWNER orders;
CREATE DATABASE payments OWNER payments;
CREATE DATABASE keycloak OWNER keycloak;

REVOKE CONNECT ON DATABASE catalog FROM PUBLIC;
REVOKE CONNECT ON DATABASE orders FROM PUBLIC;
REVOKE CONNECT ON DATABASE payments FROM PUBLIC;
REVOKE CONNECT ON DATABASE keycloak FROM PUBLIC;
