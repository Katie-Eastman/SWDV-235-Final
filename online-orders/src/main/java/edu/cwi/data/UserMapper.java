package edu.cwi.data;

import org.apache.ibatis.annotations.*;


public interface UserMapper {
    
    @Select("SELECT user_id AS id, username, '' AS password, email, first_name, last_name, role FROM users WHERE user_id = #{id}")
    User getById(int id);

    @Select("SELECT user_id AS id, username, password, email, first_name, last_name, role FROM users WHERE username = #{username}")
    User getByUsername(String username);

    @Insert("INSERT INTO users (username, password, email, first_name, last_name, role) VALUES (#{username}, #{password}, #{email}, #{firstName}, #{lastName}, #{role})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "user_id")
    int insert(User user);
}
