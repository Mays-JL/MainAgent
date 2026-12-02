package com.example.mainagent;

import java.sql.ResultSet;
import javax.sql.DataSource;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("local")
class LocalDatabaseIT {

    @Test
    void applicationCanWriteAndReadMySql(@Autowired DataSource dataSource) throws Exception {
        try (var connection = dataSource.getConnection(); var sql = connection.createStatement()) {
            sql.execute("CREATE TEMPORARY TABLE local_connection_check (id INT PRIMARY KEY)");
            try {
                sql.executeUpdate("INSERT INTO local_connection_check (id) VALUES (42)");
                try (ResultSet rows = sql.executeQuery("SELECT id FROM local_connection_check")) {
                    assertTrue(rows.next());
                    assertEquals(42, rows.getInt(1));
                }
            } finally {
                sql.execute("DROP TEMPORARY TABLE local_connection_check");
            }
        }
    }
}
