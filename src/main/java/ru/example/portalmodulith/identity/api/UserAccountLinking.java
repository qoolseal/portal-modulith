package ru.example.portalmodulith.identity.api;

public interface UserAccountLinking {

    /**
     * Метод получения данных авторизованного сотрудника
     */
    Long currentEmployeeId();

    void ensureCurrentUserLinked();

    void linkCurrentUserToEmployee(Long employeeId);
}
