# Internal Asset Tracking – MongoDB Files

MongoDB database scripts for FSD-26 Internal Asset Tracking Management System.

## Files
- `01_database_setup.js` – creates database, collections, validators and indexes.
- `02_sample_data.js` – inserts optional demonstration users and an asset.
- `03_common_queries.js` – example find, insert, update and aggregation queries.
- `04_assignment_return_rule.js` – demonstrates the critical assignment rule.

## Database
Database: `asset_tracking_db`

Collections:
- `users`
- `assets`
- `assetRequests`
- `assignments`

## Run
Open MongoDB Shell (`mongosh`) and run:
```javascript
load("01_database_setup.js")
load("02_sample_data.js")
```
Run selected examples from `03_common_queries.js` as needed. Replace sample ObjectIds before running write operations.

## Important
- Sample password hashes are placeholders, not login-ready credentials.
- The application backend must hash passwords and implement JWT authentication and role authorization.
- The backend must verify that a USER owns an assignment before accepting a return.
- The partial unique index permits at most one ACTIVE assignment per asset.
- Multi-document transactions require a replica set or supported sharded cluster; a standalone MongoDB server does not support them.
- Keep real database credentials and JWT secrets out of GitHub.

These are MongoDB database files only, not the complete frontend/backend application.
