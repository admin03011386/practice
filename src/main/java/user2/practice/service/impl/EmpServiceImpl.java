package user2.practice.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import user2.practice.mapper.EmpExprMapper;
import user2.practice.mapper.EmpMapper;
import user2.practice.pojo.Emp;
import user2.practice.pojo.EmpExpr;
import user2.practice.pojo.EmpLog;
import user2.practice.pojo.PageResult;
import user2.practice.service.EmpLogService;
import user2.practice.service.EmpService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    //添加员工
    @Autowired
    private EmpMapper empMapper;
    //添加员工工作经历
    @Autowired
    private EmpExprMapper empExprMapper;
    //添加员工日志
    @Autowired
    private EmpLogService empLogService;

    //事务控制
    @Transactional
    @Override
    public void add(Emp emp)
    {
        try {
            //添加员工
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            emp.setPassword("123456");
            empMapper.add(emp);

            //保存员工的工作经历信息
            Integer id=emp.getId();
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)){
                exprList.forEach(empExpr -> empExpr.setEmpId(id));
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "添加员工:" + emp);
            empLogService.insert(empLog);
        }

    }

    public PageResult page(Integer page, Integer size, String name, Integer gender, LocalDate begin, LocalDate end)
    {
        //获得总记录数
        Long total = empMapper.count();
        //获得当前页数据
        Integer start = (page - 1) * size;
        List<Emp> rows = empMapper.page(start, size, name, gender, begin, end);
        //组装并返回结果
        return new PageResult(total, rows);
    }

    public List<Emp> findAll()
    {
        return empMapper.findAll();
    }

}
