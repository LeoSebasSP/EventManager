package com.eventmanager.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    private Short id;

    @Column(length = 30, nullable = false, unique = true)
    private String name;

    public Role() {
    }

    public Role(String name, Short id) {
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.id = Objects.requireNonNull(id, "id cannot be null");
    }

    public Short getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Role role)) return false;
        return id != null && Objects.equals(id, role.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Role{" + id + ", '" + name + "'}";
    }
}
