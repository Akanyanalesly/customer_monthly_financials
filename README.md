# customer-financials-api

Spring Boot (Kotlin) API that exposes monthly customer financial data from
the `hive` MySQL database to a 3PP (third-party provider) consumer, keyed
by MSISDN.

## 1. Database

Table: `` `fintech.dm_customer_monthly_financials` `` (the dot is a literal
part of the table name — created with backticks) inside database `hive`.

```sql
CREATE DATABASE IF NOT EXISTS hive;
USE hive;

CREATE TABLE `fintech.dm_customer_monthly_financials` (
    month_key           VARCHAR(20),
    msisdn               VARCHAR(20),
    total_turnover        DOUBLE,
    total_transactions    BIGINT,
    total_income          DOUBLE,
    total_outgoing        DOUBLE,
    utilities_payment     DOUBLE,
    p2p_income            DOUBLE,
    b2p_g2p_income        DOUBLE,
    p2b_p2g_outgoing      DOUBLE
) ENGINE=InnoDB;

INSERT INTO `fintech.dm_customer_monthly_financials`
(month_key, msisdn, total_turnover, total_transactions, total_income, total_outgoing, utilities_payment, p2p_income, b2p_g2p_income, p2b_p2g_outgoing)
VALUES
('2026-06', '250788111111', 150000.50, 42, 90000.00, 60000.50, 15000.00, 30000.00, 45000.00, 20000.00),
('2026-07', '250788111111', 175000.00, 50, 100000.00, 75000.00, 18000.00, 35000.00, 47000.00, 22000.00);
```

## 2. Configure & run

Set your DB credentials as env vars (or edit `application.yml` directly):

```bash
export DB_USERNAME=root
export DB_PASSWORD=yourpassword
export THIRD_PARTY_API_KEY=some-long-random-secret

./gradlew bootRun
```

App starts on `http://localhost:8080`.

## 3. Calling it from Postman

**Request**
- Method: `POST`
- URL: `http://localhost:8080/api/v1/customer-financials`
- Headers:
  - `Content-Type: application/json`
  - `x-api-key: some-long-random-secret`  (must match `THIRD_PARTY_API_KEY`)
- Body (raw JSON):

```json
{
  "msisdn": "250788111111"
}
```

Optionally add `"monthKey": "2026-07"` to filter to one month.

**Success response — `200 OK`**

```json
{
  "status": "SUCCESS",
  "msisdn": "250788111111",
  "data": [
    {
      "monthKey": "2026-07",
      "totalTurnover": 175000.0,
      "totalTransactions": 50,
      "totalIncome": 100000.0,
      "totalOutgoing": 75000.0,
      "utilitiesPayment": 18000.0,
      "p2pIncome": 35000.0,
      "b2pG2pIncome": 47000.0,
      "p2bP2gOutgoing": 22000.0
    }
  ]
}
```

**Not found — `404 Not Found`**

```json
{
  "status": "ERROR",
  "errorCode": "MSISDN_NOT_FOUND",
  "message": "No financial records found for MSISDN: 250788111111"
}
```

**Missing/invalid API key — `401 Unauthorized`**

```json
{
  "status": "ERROR",
  "errorCode": "UNAUTHORIZED",
  "message": "Missing or invalid x-api-key header"
}
```

## 4. Authentication mechanism (for the 3PP)

Current implementation: a shared **API key** sent as the `x-api-key` header
on every request (see `security/ApiKeyAuthFilter.kt`), validated against
`security.api-key` in `application.yml`. Fast to ship, fine for a single
known consumer, best paired with IP whitelisting and HTTPS in production.

If the integration later needs individually revocable credentials or
multiple 3PP consumers, swap this for **OAuth2 Client Credentials Grant**
(the 3PP exchanges a `client_id`/`client_secret` for a short-lived bearer
token from an auth server, then sends `Authorization: Bearer <token>`).
Only `security/` changes — controller and service stay the same.
