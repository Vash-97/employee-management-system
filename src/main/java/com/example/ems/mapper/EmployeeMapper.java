package com.example.ems.mapper;

import com.example.ems.dto.EmployeeDetailDTO;
import com.example.ems.entity.Employee;
import org.apache.ibatis.annotations.*;
import com.example.ems.dto.EmployeeQueryDTO;
import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface EmployeeMapper {

    @Select("SELECT name FROM employees WHERE id = #{id}")
    String findNameById(Integer id);

    @Select("SELECT * FROM employees WHERE id = #{id}")
    Employee findById(Integer id);

    @Insert("""
        INSERT INTO employees (name, salary)
        VALUES (#{name}, #{salary})
        """)
    int insert(Employee employee);

    @Update("""
            <script>
            UPDATE employees
            <set>
                <if test="name != null">
                name = #{name},
                </if>
                <if test="salary != null">
                salary = #{salary},
                </if>
            </set>
            WHERE id = #{id}
            </script>
            """)
    int update(Employee employee);

    @Delete("DELETE FROM employees WHERE id = #{id}")
    int delete(Integer id);

    @Select("SELECT * FROM employees ORDER BY id LIMIT #{pageSize} OFFSET #{offset}")
    List<Employee> findAll(@Param("pageSize") int pageSize, @Param("offset") int offset);

    @Select("SELECT COUNT(*) FROM employees")
    long countEmployees();

    @Update("UPDATE employees SET salary = salary + #{amount}")
    int increaseAllSalary(BigDecimal amount);

    @Select("""
        <script>
        SELECT * FROM employees
        <where>
            <if test="query.name != null and query.name != ''">
                AND name LIKE CONCAT('%', #{query.name}, '%')
            </if>
            <if test="query.minSalary != null">
                AND salary >= #{query.minSalary}
            </if>
            <if test="query.maxSalary != null">
                AND salary &lt;= #{query.maxSalary}
            </if>
            <if test="query.departmentId != null">
                AND department_id = #{query.departmentId}
            </if>
        </where>
        ORDER BY id
        LIMIT #{pageSize} OFFSET #{offset}
        </script>
        """)
    List<Employee> searchEmployees(@Param("query") EmployeeQueryDTO queryDTO,
                                   @Param("pageSize") int pageSize,
                                   @Param("offset") int offset);

    @Select("""
            <script>
            SELECT COUNT(*) FROM employees
            <where>
                <if test="name != null and name != ''">
                    AND name LIKE CONCAT('%', #{name}, '%')
                </if>
                <if test="minSalary != null">
                    AND salary >= #{minSalary}
                </if>
                <if test="maxSalary != null">
                    AND salary &lt;= #{maxSalary}
                </if>
                <if test="departmentId != null">
                    AND department_id = #{departmentId}
                </if>
            </where>
            </script>
            """)
    long countSearchEmployees(EmployeeQueryDTO queryDTO);

    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "salary", column = "salary"),
            @Result(property = "departmentName", column = "department_name")
    })
    @Select("""
            SELECT
                e.id,
                e.name,
                e.salary,
                d.name AS department_name
            FROM employees e
            LEFT JOIN departments d
                ON e.department_id = d.id
            """)
    List<EmployeeDetailDTO> findAllEmployeeDetails();

    @Update("""
        UPDATE employees
        SET department_id = #{departmentId}
        WHERE id = #{employeeId}
        """)
    int updateDepartment(
            @Param("employeeId") Integer employeeId,
            @Param("departmentId") Integer departmentId
    );

    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "salary", column = "salary"),
            @Result(property = "departmentName", column = "department_name")
    })
    @Select("""
            <script>
            SELECT
                e.id,
                e.name,
                e.salary,
                d.name AS department_name
            FROM employees e
            LEFT JOIN departments d
                ON e.department_id = d.id
            <where>
                <if test="query.name != null and query.name != ''">
                    AND e.name LIKE CONCAT('%', #{query.name}, '%')
                </if>
                <if test="query.minSalary != null">
                    AND e.salary >= #{query.minSalary}
                </if>
                <if test="query.maxSalary != null">
                    AND e.salary &lt;= #{query.maxSalary}
                </if>
                <if test="query.departmentId != null">
                    AND e.department_id = #{query.departmentId}
                </if>
            </where>
            LIMIT #{pageSize} OFFSET #{offset}
            </script>
            """)
    List<EmployeeDetailDTO> searchEmployeeDetails(
            @Param("query") EmployeeQueryDTO queryDTO,
            @Param("pageSize") int pageSize,
            @Param("offset") int offset
    );
}