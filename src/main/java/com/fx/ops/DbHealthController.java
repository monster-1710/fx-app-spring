package com.fx.ops;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/** Quick "did the DB come up seeded" probe. GET /api/health/db -> row counts per table. */
@RestController
public class DbHealthController {

    private final JdbcTemplate jdbc;

    public DbHealthController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/api/health/db")
    public Map<String, Integer> health() {
        return Map.of(
                "currency", jdbc.queryForObject("SELECT COUNT(*) FROM currency", Integer.class),
                "account", jdbc.queryForObject("SELECT COUNT(*) FROM account", Integer.class),
                "fx_rate", jdbc.queryForObject("SELECT COUNT(*) FROM fx_rate", Integer.class),
                "transfer", jdbc.queryForObject("SELECT COUNT(*) FROM transfer", Integer.class));
    }
}
