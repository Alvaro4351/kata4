# Kata 4 - Web service with Javalin

## Goal

A small web service that keeps Formula 1 drivers in memory. It can find a driver by number and register new ones.

The aim is to use Javalin while keeping the logic, the HTTP part and the JSON conversion separate.

## How to build and run

1. Clone the repository and open it in IntelliJ IDEA as a Maven project.
2. Use JDK 21.
3. Run the `Main` class.

The service starts at `http://localhost:8080`.

## Dependencies and JDK version

- JDK 21 and Maven
- Javalin 7.2.4
- Gson 2.14.0
- SLF4J Simple 2.0.17
- JUnit 5.13.4 (only for tests)

## Structure and main classes

- `application`: the logic, without Javalin or Gson.
  - `Driver`: a driver, which checks its own data.
  - `FindDriver` and `RegisterDriver`: the two use cases.
  - `DriverRepository`: the port to find and store drivers.
- `infrastructure`: the technical part.
  - `FindDriverEndPoint` and `RegisterDriverEndPoint`: read the request, call the use case and send the response.
  - `InMemoryDriverRepository`: stores the drivers in a map.
  - `GsonJsonMapper`: converts JSON with Gson.
  - `WebServer`: sets up the routes and the errors.
- `Main`: creates and connects everything.

## Port, routes and data

Port: 8080. All the responses are JSON.

| Route | Data | Success | Errors |
|---|---|---|---|
| `GET /drivers/{number}` | Driver number in the route | 200 | 400 if it is not an integer, 404 if it does not exist |
| `POST /drivers` | JSON with `number` (1 to 99), `name` and `team` | 201 | 400 if the data is not valid or the number is taken |

The service starts with Fernando Alonso (14) and Carlos Sainz (55).

These examples are for Windows PowerShell. On Linux or macOS, use `curl` instead of `curl.exe`.

```
curl.exe -i http://localhost:8080/drivers/14
```

Response: `200` and `{"number":14,"name":"Fernando Alonso","team":"Aston Martin"}`

```
echo '{"number":16,"name":"Charles Leclerc","team":"Ferrari"}' | curl.exe -i -X POST http://localhost:8080/drivers -H "Content-Type: application/json" -d "@-"
```

Response: `201` and `{"number":16,"name":"Charles Leclerc","team":"Ferrari"}`

```
echo '{"number":20}' | curl.exe -i -X POST http://localhost:8080/drivers -H "Content-Type: application/json" -d "@-"
```

Response: `400` and `{"message":"name is required"}`

## Video



## How the kata was repeated

The kata was done three times from scratch, each one in its own branch:

- `repetition-1`: first version.
- `repetition-2`: changes a validation message in `Driver`.
- `repetition-3`: changes the sample drivers in `Main` and adds two tests. This is the final version, merged into `master`.

## Verification

Four JUnit tests check the two use cases without starting the server.

The service was also tested with curl, in this order:

| Request | Status | Result |
|---|---|---|
| `GET /drivers/14` | 200 | Fernando Alonso |
| `GET /drivers/99` | 404 | `there is no driver with number 99` |
| `GET /drivers/hello` | 400 | `the driver number must be an integer` |
| `POST` Leclerc with number 16 | 201 | Charles Leclerc |
| `GET /drivers/16` | 200 | Charles Leclerc, so he was stored |
| `POST` with number 14 | 400 | `number 14 is already taken` |
| `POST` with number 100 | 400 | `number must be between 1 and 99` |
| `POST` without a name | 400 | `name is required` |
| `POST` with broken JSON | 400 | `the body does not have the expected JSON format` |
