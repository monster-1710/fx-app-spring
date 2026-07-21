# Boot anatomy notes

## `@SpringBootApplication` — three annotations in one

- **`@Configuration`** — this class can define beans (e.g. via `@Bean` methods); it is
  itself a source of bean definitions for the container.
- **`@EnableAutoConfiguration`** — Spring Boot looks at what's on the classpath (e.g.
  `spring-boot-starter-web`) and guesses sensible defaults for you (embedded Tomcat,
  Jackson JSON conversion, etc.) instead of you wiring them by hand.
- **`@ComponentScan`** — starts scanning for `@Component`/`@Service`/`@RestController`/
  etc. beans starting in *this class's package* (`com.fx`) and everything below it. This
  is why `FxAppSpringApplication` must stay at the root of the `com.fx` package tree.

## Property override chain

Order of precedence (last one wins): **defaults ← `application.properties` ← environment
variables ← command-line arguments**.

Verified: `application.properties` sets `server.port=8080`. Running with
`./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081` started Tomcat on
**8081** instead — `curl -i localhost:8081/` returned 404 (alive, just nothing mapped),
proving the CLI arg won.

**Q: if `application.properties` says `server.port=8080` and the CLI passes
`--server.port=8081`, which wins?**
A: The CLI argument (8081). Command-line arguments are the last and highest-priority
source in Boot's property chain, so they override anything set in
`application.properties`.

## First controller

`com.fx.api.web.PingController` — `@RestController` + `@GetMapping("/ping")` returning a
`Map<String,String>`. Jackson serialises it straight to JSON because `@RestController` =
`@Controller` + `@ResponseBody`.

`curl -i localhost:8080/ping` → **200**, body `{"app":"fx-app-spring","status":"ok"}`.
