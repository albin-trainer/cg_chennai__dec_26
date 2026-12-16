# Flight Booking Tool Calling

Spring Boot and Spring AI demo exposing flight search and simulated booking tools to an OpenAI chat model.

## Run

Set `OPENAI_API_KEY` in the environment, then run the application with Maven:

```powershell
$env:OPENAI_API_KEY = "your-api-key"
mvn spring-boot:run
```

Send a POST request to `/api/flights/booking` with JSON such as `{"userReq":"Find a flight from SFO to JFK on 2026-12-20"}`.

The included tool data is static demo data. Booking is simulated and does not purchase a real ticket.
