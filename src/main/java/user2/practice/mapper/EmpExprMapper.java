package user2.practice.mapper;

import org.apache.ibatis.annotations.Mapper;
import user2.practice.pojo.EmpExpr;

import java.util.List;

@Mapper
public interface EmpExprMapper {


    void insertBatch(List<EmpExpr> exprList);

}
