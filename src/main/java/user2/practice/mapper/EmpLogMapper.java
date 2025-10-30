package user2.practice.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import user2.practice.pojo.EmpLog;

@Mapper
public interface EmpLogMapper {

    @Insert("insert into emplog(operate_time, info) values(#{operateTime}, #{info})")
    void insert(EmpLog empLog);
}
