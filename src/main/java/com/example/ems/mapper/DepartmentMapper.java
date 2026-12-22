package com.example.ems.mapper;

import com.example.ems.entity.Department;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DepartmentMapper {
    @Select("SELECT * FROM departments")
    List<Department> findAllDepartments();

    @Insert("""
            INSERT INTO departments (name)
            VALUES (#{name})
            """)
    int insert(Department department);

    @Update("""
            UPDATE departments
            SET name = #{name}
            WHERE id = #{id}
            """)
    int update(Department department);

    @Delete("""
            DELETE FROM departments
            WHERE id = #{id}
            """)
    int delete(Integer id);

    @Select("""
            SELECT * FROM departments
            WHERE id = #{id}
            """)
    Department findById(Integer id);
}
