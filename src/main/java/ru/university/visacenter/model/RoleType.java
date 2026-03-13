package ru.university.visacenter.model;

public enum RoleType {
    ROLE_USER,
    ROLE_SUPERUSER;

    public boolean isSuperuser() {
        return this == ROLE_SUPERUSER;
    }
}
