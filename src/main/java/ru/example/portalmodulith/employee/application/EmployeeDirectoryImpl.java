package ru.example.portalmodulith.employee.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.example.portalmodulith.employee.api.EmployeeDirectory;
import ru.example.portalmodulith.employee.api.EmployeeView;
import ru.example.portalmodulith.employee.domain.EmployeeRepository;

import java.util.List;
import java.util.Optional;

/**
 * Реализация методов для чтения данных сотрудника
 */
@Slf4j
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class EmployeeDirectoryImpl implements EmployeeDirectory {

    private final EmployeeRepository employeeRepository;

    @Override
    public Optional<EmployeeView> findById(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .map(EmployeeView::from);
    }

    @Override
    public List<EmployeeView> findByCorporateEmail(String email) {
        log.info("EmployeeDirectoryImpl.findByCorporateEmail({})", email);
        return employeeRepository.findByCorporateEmailIgnoreCase(email)
                .stream()
                .map(EmployeeView::from)
                .toList();
    }

    @Override
    public List<EmployeeView> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeView::from)
                .toList();
    }
}
