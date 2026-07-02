# Expense Tracker (Docker)

## Basic Setup

## Run with Docker

```bash
docker compose up --build
```

App runs at `http://localhost:8080`.

## Open in browser
- UI: [http://localhost:8080/expenses](http://localhost:8080/expenses)
- API: [http://localhost:8080/api/expenses](http://localhost:8080/api/expenses)

## Use the App

- Add an expense:
  - Enter `Description`, `Amount`, and `Date`
  - Click `Add Expense`

- Search/filter expenses:
  - `Search description` for text
  - Date picker for exact date
  - Month picker (`Search by month`) for month/year
  - `Amount filter` + `Amount value` for greater-than/less-than
  - Click `Search` to apply filters, `Reset` to clear

- Delete an expense:
  - Click `Delete` on a row

- Total spent:
  - Shown at the bottom of the table for currently displayed results

## Stop the app
```bash
docker compose down
```

## Debug Help

- Check container status:
  ```bash
  docker compose ps
  ```

- Check app logs:
  ```bash
  docker compose logs -f app
  ```

- Check database logs:
  ```bash
  docker compose logs -f postgres
  ```

- If ports are busy (`8080`):
  - stop the process using that port, then re-run `docker compose up --build -d`

- If you want a fresh database:
  ```bash
  docker compose down -v
  docker compose up --build -d
  ```