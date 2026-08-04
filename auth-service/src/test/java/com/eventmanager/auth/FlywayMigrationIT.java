package com.eventmanager.auth;

import com.eventmanager.auth.entity.Role;
import com.eventmanager.auth.entity.User;
import com.eventmanager.auth.repository.RoleRepository;
import com.eventmanager.auth.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
class FlywayMigrationIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18-alpine");

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Execute the two migrations and ensure they are recorded in the Flyway history")
    void applyTwoMigrations() {
        List<String> versions = jdbc.queryForList(
            "SELECT version FROM flyway_schema_history WHERE success = true ORDER BY installed_rank",
            String.class);

        assertThat(versions).containsExactly("1", "2");
    }

    @Test
    @DisplayName("Validate the roles' table exactly two rows: USER y ADMIN")
    void createOnlyTwoRoles() {
        assertThat(roleRepository.count()).isEqualTo(2);
        assertThat(roleRepository.findAll())
            .extracting(Role::getName)
            .containsExactlyInAnyOrder("USER", "ADMIN");
    }

    @Test
    @DisplayName("Validate the creation of three tables in Postgres' schema")
    void createThreeTablesInPostgres() {
        List<String> tables = jdbc.queryForList(
            "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'",
            String.class);

        assertThat(tables).contains("users", "roles", "user_roles");
    }

    @Test
    @DisplayName("Validate the creation of the user admin with the two roles and the password hashed")
    void createUserAdmin() {
        User admin = userRepository.findByUsername("admin").orElseThrow();

        assertThat(admin.getEmail()).isEqualTo("admin@eventmanager.com");
        assertThat(admin.isEnabled()).isTrue();
        assertThat(admin.getPassword())
            .as("Save the password hashed")
            .startsWith("$2a$12$")
            .isNotEqualTo("12345");
        assertThat(admin.getRoles())
            .extracting(Role::getName)
            .containsExactlyInAnyOrder("USER", "ADMIN");
    }
}
