# API design

Designed before coding — see Task 4 step 1.

| Operation | Verb | Path | Success | Failure modes |
|---|---|---|---|---|
| List all latest rates | `GET` | `/api/rates` | 200, `List<Rate>` | — (empty list would still be 200) |
| Get one pair's latest rate | `GET` | `/api/rates/{base}/{quote}` | 200, `Rate` | 404 — unknown pair |
| Create a conversion | `POST` | `/api/conversions` | **201**, `ConversionResult` | 400 — bad payload (invalid currency code, non-positive amount); 404 — unknown pair |

All failure bodies are clean JSON — `{"error": "<message>"}` — produced by
`ApiExceptionHandler`, never a stack trace.
