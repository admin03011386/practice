package user2.practice.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import user2.practice.mapper.EmpLogMapper;
import user2.practice.pojo.EmpLog;
import user2.practice.service.EmpLogService;

@Service
public class EmpLogServiceImpl implements EmpLogService {
    @Autowired
    private EmpLogMapper empLogMapper;

    @Transactional
    @Override
    public void insert(EmpLog empLog)
    {
        empLogMapper.insert(empLog);
    }
}
