package com.example.ems.service;
import com.example.ems.common.PageResult;
import com.example.ems.dto.EmployeeDTO;
import com.example.ems.dto.EmployeeQueryDTO;
import com.example.ems.dto.UpdateEmployeeDTO;
import com.example.ems.entity.Employee;
import com.example.ems.exception.BusinessException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.ems.mapper.EmployeeMapper;
import com.example.ems.mapper.DepartmentMapper;

import java.math.BigDecimal;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @InjectMocks
    private EmployeeService employeeService;
    @Mock
    private EmployeeMapper employeeMapper;
    @Mock
    private DepartmentMapper departmentMapper;

    @Test
    void getEmployeeById_shouldReturnEmployee_whenEmployeeExists() {
        Employee employee = new Employee(1, "张三", new BigDecimal("8000.00"));
        when(employeeMapper.findById(1)).thenReturn(employee);
        Employee result = employeeService.getEmployeeById(1);
        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("张三", result.getName());
        verify(employeeMapper).findById(1);
    }

    @Test
    void getEmployeeById_shouldThrowException_whenEmployeeNotExists() {
        when(employeeMapper.findById(999)).thenReturn(null);
        BusinessException exception = assertThrows(BusinessException.class, () -> {
            employeeService.getEmployeeById(999);
        });
        assertEquals("员工不存在", exception.getMessage());
        verify(employeeMapper, times(1)).findById(999);
    }

    @Test
    void addEmployee_shouldReturnTrue_whenInsertSuccess() {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setName("王五");
        employeeDTO.setSalary(new BigDecimal("9000.00"));
        when(employeeMapper.insert(any(Employee.class))).thenReturn(1);
        ArgumentCaptor<Employee> captor =
                ArgumentCaptor.forClass(Employee.class);
        boolean result = employeeService.addEmployee(employeeDTO);
        assertTrue(result);
        verify(employeeMapper).insert(captor.capture());
        Employee savedEmployee = captor.getValue();
        assertEquals("王五", savedEmployee.getName());

        assertEquals(
                0,
                savedEmployee.getSalary().compareTo(new BigDecimal("9000.00"))
        );
    }

    @Test
    void addEmployee_shouldReturnFalse_whenInsertFail() {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setName("赵六");
        employeeDTO.setSalary(new BigDecimal("7500.00"));
        when(employeeMapper.insert(any(Employee.class))).thenReturn(0);
        boolean result = employeeService.addEmployee(employeeDTO);
        assertFalse(result);
        verify(employeeMapper, times(1)).insert(any(Employee.class));
    }

    @Test
    void updateEmployee_shouldReturnTrue_whenUpdateSuccess() {
        UpdateEmployeeDTO updateEmployeeDTO = new UpdateEmployeeDTO();
        updateEmployeeDTO.setName("王五");
        updateEmployeeDTO.setSalary(new BigDecimal("9500.00"));
        ArgumentCaptor<Employee> captor =
                ArgumentCaptor.forClass(Employee.class);
        when(employeeMapper.update(any(Employee.class))).thenReturn(1);
        boolean result = employeeService.updateEmployee(1, updateEmployeeDTO);
        assertTrue(result);
        verify(employeeMapper).update(captor.capture());
        Employee updatedEmployee = captor.getValue();
        assertEquals(1, updatedEmployee.getId());
        assertEquals("王五", updatedEmployee.getName());
        assertEquals(
                0,
                updatedEmployee.getSalary().compareTo(new BigDecimal("9500.00"))
        );
    }

    @Test
    void updateEmployee_shouldReturnFalse_whenUpdateFail() {
        UpdateEmployeeDTO updateEmployeeDTO = new UpdateEmployeeDTO();
        updateEmployeeDTO.setName("赵六");
        updateEmployeeDTO.setSalary(new BigDecimal("7500.00"));
        when(employeeMapper.update(any(Employee.class))).thenReturn(0);
        boolean result = employeeService.updateEmployee(1, updateEmployeeDTO);
        assertFalse(result);
        verify(employeeMapper, times(1)).update(any(Employee.class));
    }

    @Test
    void updateEmployee_shouldReturnFalse_whenNoFieldsProvided() {
        UpdateEmployeeDTO updateEmployeeDTO = new UpdateEmployeeDTO();
        boolean result = employeeService.updateEmployee(1, updateEmployeeDTO);
        assertFalse(result);
        verify(employeeMapper, never()).update(any(Employee.class));
    }

    @Test
    void deleteEmployee_shouldReturnTrue_whenDeleteSuccess() {
        when(employeeMapper.delete(1)).thenReturn(1);
        boolean result = employeeService.deleteEmployee(1);
        assertTrue(result);
        verify(employeeMapper, times(1)).delete(1);
    }

    @Test
    void deleteEmployee_shouldReturnFalse_whenDeleteFail() {
        when(employeeMapper.delete(999)).thenReturn(0);
        boolean result = employeeService.deleteEmployee(999);
        assertFalse(result);
        verify(employeeMapper, times(1)).delete(999);
    }

    @Test
    void increaseAllSalary_shouldReturnAffectedRows_whenIncreaseSuccess() {
        BigDecimal amount = new BigDecimal("500.00");
        when(employeeMapper.increaseAllSalary(amount)).thenReturn(5);
        int result = employeeService.increaseAllSalary(amount);

        assertEquals(5, result);
        verify(employeeMapper, times(1)).increaseAllSalary(amount);
    }

    @Test
    void increaseAllSalary_shouldReturnZero_whenNoEmployeesAffected() {
        BigDecimal amount = new BigDecimal("500.00");
        when(employeeMapper.increaseAllSalary(amount)).thenReturn(0);
        int result = employeeService.increaseAllSalary(amount);
        assertEquals(0, result);
        verify(employeeMapper, times(1)).increaseAllSalary(amount);
    }

    @Test
    void searchEmployees_shouldReturnPageResult_whenSearchSuccess() {
        // 1. 创建查询条件
        EmployeeQueryDTO queryDTO = new EmployeeQueryDTO();
        queryDTO.setName("王");
        queryDTO.setMinSalary(new BigDecimal("5000"));
        queryDTO.setMaxSalary(new BigDecimal("10000"));

        // 2. 设置分页参数
        int page = 2;
        int pageSize = 2;

        // 3. 准备模拟的员工集合
        Employee employee1 = new Employee();
        employee1.setId(1);
        employee1.setName("王五");
        employee1.setSalary(new BigDecimal("9000.00"));

        Employee employee2 = new Employee();
        employee2.setId(2);
        employee2.setName("王六");
        employee2.setSalary(new BigDecimal("8000.00"));

        List<Employee> records = List.of(employee1, employee2);

        // 4. TODO：模拟两个 Mapper 方法
        when(employeeMapper.countSearchEmployees(queryDTO)).thenReturn(5L);
        when(employeeMapper.searchEmployees(queryDTO, 2, 2)).thenReturn(records);
        PageResult<Employee> result = employeeService.searchEmployees(queryDTO, page, pageSize);
        assertEquals(5L, result.getTotal());
        assertEquals(2, result.getPage());
        assertEquals(2, result.getPageSize());
        assertEquals(3L, result.getTotalPages());
        assertEquals(2, result.getRecords().size());
        assertEquals("王五", result.getRecords().get(0).getName());
        assertEquals("王六", result.getRecords().get(1).getName());
        verify(employeeMapper, times(1)).countSearchEmployees(queryDTO);
        verify(employeeMapper, times(1)).searchEmployees(queryDTO, 2, 2);
    }

    @Test
    void searchEmployees_shouldReturnEmptyPage_whenNoEmployeesFound() {
        EmployeeQueryDTO queryDTO = new EmployeeQueryDTO();
        when(employeeMapper.countSearchEmployees(queryDTO)).thenReturn(0L);
        when(employeeMapper.searchEmployees(queryDTO, 10, 0)).thenReturn(List.of());
        PageResult<Employee> result = employeeService.searchEmployees(queryDTO, 1, 10);
        assertEquals(0L, result.getTotal());
        assertEquals(1, result.getPage());
        assertEquals(10, result.getPageSize());
        assertEquals(0L, result.getTotalPages());
        assertEquals(0, result.getRecords().size());
        verify(employeeMapper, times(1)).countSearchEmployees(queryDTO);
        verify(employeeMapper, times(1)).searchEmployees(queryDTO, 10, 0);
    }

    @Test
    void searchEmployees_shouldThrowException_whenMapperFails() {
        EmployeeQueryDTO queryDTO = new EmployeeQueryDTO();
        when(employeeMapper.countSearchEmployees(queryDTO))
                .thenThrow(new RuntimeException());
        assertThrows(RuntimeException.class, () -> {
            employeeService.searchEmployees(queryDTO, 1, 10);
        });
        verify(employeeMapper, times(1)).countSearchEmployees(queryDTO);
        verify(employeeMapper, never()).searchEmployees(queryDTO, 10, 0);
    }

    @Test
    void addEmployee_shouldAcceptZeroSalary_whenSalaryIsZero() {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setName("王五");
        employeeDTO.setSalary(BigDecimal.ZERO);
        when(employeeMapper.insert(any(Employee.class))).thenReturn(1);
        boolean result = employeeService.addEmployee(employeeDTO);
        assertTrue(result);
        ArgumentCaptor<Employee> captor = ArgumentCaptor.forClass(Employee.class);
        verify(employeeMapper).insert(captor.capture());
        Employee savedEmployee = captor.getValue();
        assertEquals(0, savedEmployee.getSalary().compareTo(BigDecimal.ZERO));
    }

    @Test
    void addEmployee_shouldThrowException_whenMapperFails() {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setName("王五");
        employeeDTO.setSalary(new BigDecimal("9000.00"));
        when(employeeMapper.insert(any(Employee.class))).thenThrow(new RuntimeException());
        assertThrows(RuntimeException.class, () -> {
            employeeService.addEmployee(employeeDTO);
        });
        verify(employeeMapper, times(1)).insert(any(Employee.class));
    }
}
