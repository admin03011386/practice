package user2.practice.mapper;

import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;
import user2.practice.pojo.Dept;

import java.util.List;

@Mapper
public interface DeptMapper {

    @Select("select * from dept")
    List<Dept> findAll();

    @Delete("delete from dept where id = #{deptId}")
    void deleteById(Integer deptId);

    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void add(Dept dept);

    @Select("select * from dept where id = #{deptId}")
    Dept findById(Integer deptId);

    @Update("update dept set name = #{name}, update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
