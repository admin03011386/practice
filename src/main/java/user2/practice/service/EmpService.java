package user2.practice.service;

import user2.practice.pojo.Emp;
import user2.practice.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {

    List<Emp> findAll();

    PageResult page(Integer page, Integer size, String name, Integer gender, LocalDate begin, LocalDate end);

    void add(Emp emp);

}
