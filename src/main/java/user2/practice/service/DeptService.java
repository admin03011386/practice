package user2.practice.service;

import user2.practice.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> findAll();

    void deleteById(Integer deptId);

    void add(Dept dept);

    Dept findById(Integer deptId);

    void update(Dept dept);
}
