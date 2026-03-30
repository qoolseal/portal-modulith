package ru.example.portalmodulith.employee.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.example.portalmodulith.employee.domain.enums.ActivityStatus;
import ru.example.portalmodulith.employee.domain.enums.EmployeeSource;
import ru.example.portalmodulith.employee.domain.enums.WorkFormat;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;


/**
 * База сотрудников
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "employee",
        schema = "employee",
        indexes = {
                @Index(name = "ix_employee_last_name", columnList = "lastName"),
                @Index(name = "ix_employee_department_id", columnList = "departmentId")
        }
)
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //ФИО
    @Column(nullable = false, length = 100)
    private String firstName;
    @Column(nullable = false, length = 100)
    private String lastName;
    @Column(length = 100)
    private String middleName; // отчество

    // Контакты (в отдельную таблицу потом)
    @Column(length = 50)
    private String corporateEmail;

    @Column(length = 50)
    private String phone;

    @Column(nullable = false)
    private boolean phoneVerified = false;

    // источник загрузки данных о сотруднике
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EmployeeSource source;

    // Формат работы
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private WorkFormat workFormat = WorkFormat.UNDEFINED;

    // Даты
    private LocalDate hireDate;
    private LocalDate terminationDate;

    // Статус активности (отпуск/отгул/больничный)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ActivityStatus activityStatus = ActivityStatus.UNDEFINED;

    // Руководитель (self FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", foreignKey = @ForeignKey(name = "fk_employee_manager"))
    private Employee manager;

    // Место в организации (FK -> core.*) - замена на @ManyToOne, когда добавим таблицы
    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "team_id")
    private Long teamId;

    @Column(name = "position_id")
    private Long positionId;

    // Зарплата, по дефолту рубли
    // Вынести в отдельную таблицу для ограничения доступа
    @Column(precision = 14, scale = 2)
    private BigDecimal salaryAmount;


    // Тех. поля
    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    @Column(nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}
