package com.example.ems.mapper;

import com.example.ems.entity.SysUser;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SysUserMapper {

    @Select("""
            SELECT id, username, password, role,
                   employee_id, status, create_time, update_time
            FROM sys_user
            WHERE username = #{username}
            """)
    SysUser findByUsername(@Param("username") String username);

    @Select("""
            SELECT id, username, password, role,
                   employee_id, status, create_time, update_time
            FROM sys_user
            WHERE id = #{id}
            """)
    SysUser findById(@Param("id") Long id);

    @Insert("""
        INSERT INTO sys_user
        (username, password, role, employee_id, status)
        VALUES
        (#{username}, #{password}, #{role}, #{employeeId}, #{status})
        """)
    int insert(SysUser sysUser);
}