    /*
----------------------------------
- Create your migration scripts here
----------------------------------
*/


DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS items;
DROP TABLE IF EXISTS bounties;
DROP TABLE IF EXISTS bounty_claims;
DROP TABLE IF EXISTS bounty_issues;
DROP TABLE IF EXISTS purchases;
DROP TABLE IF EXISTS sales;
DROP TABLE IF EXISTS favorites;


CREATE TABLE users
(
  id       VARCHAR PRIMARY KEY,
  username VARCHAR NOT NULL,
  isAdmin  BOOLEAN NOT NULL
);

CREATE TABLE items
(
  id          VARCHAR PRIMARY KEY,
  name       VARCHAR NOT NULL,
  description     VARCHAR NOT NULL,
  price        DOUBLE PRECISION NOT NULL,
  is_resource BOOLEAN NOT NULL,
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP NOT NULL
);

CREATE TABLE bounties
(
  id            VARCHAR PRIMARY KEY,
  issuer_id   VARCHAR NOT NULL,
  claimer_id VARCHAR,
  name  VARCHAR NOT NULL,
  reward        FLOAT NOT NULL,
  amount       FLOAT NOT NULL,
  status  VARCHAR NOT NULL,
  deadline_date  DATE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE bounty_claims
(
  id            VARCHAR PRIMARY KEY,
  bounty_id     VARCHAR NOT NULL,
  user_id       VARCHAR NOT NULL,
  claim_date    DATE
);

CREATE TABLE bounty_issues
(
    id            VARCHAR PRIMARY KEY,
    bounty_id     VARCHAR NOT NULL,
    user_id       VARCHAR NOT NULL,
    issue_date    DATE
);

CREATE TABLE purchases
(
  id            VARCHAR PRIMARY KEY,
  item_id       VARCHAR NOT NULL,
  user_id       VARCHAR NOT NULL,
  amount        FLOAT NOT NULL,
  purchase_date DATE,
  price         FLOAT NOT NULL
);

CREATE TABLE sales
(
    id            VARCHAR PRIMARY KEY,
    item_id     VARCHAR NOT NULL,
    user_id       VARCHAR NOT NULL,
    amount        FLOAT NOT NULL,
    sale_date     DATE,
    price       FLOAT NOT NULL
);

CREATE TABLE favorites
(
    bounty_id     VARCHAR NOT NULL,
    user_id       VARCHAR NOT NULL
);
