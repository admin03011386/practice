package user2.practice.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import user2.practice.pojo.Dept;
import user2.practice.pojo.Result;
import user2.practice.service.DeptService;

import java.util.List;

@Slf4j
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    // 修改部门
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept) {
        log.info("修改部门:id为{}的部门名改为{}", dept.getId(), dept.getName());
        deptService.update(dept);
        return Result.success();
    }

    // 修改部门的查询回显部分
    @GetMapping("/depts/{id}")
    public Result findById(@PathVariable("id") Integer deptId) {
        log.info("查询部门:id为{}的部门信息", deptId);
        Dept dept = deptService.findById(deptId);
        return Result.success(dept);
    }

    // 添加部门
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept) {
        log.info("添加部门:{}", dept);
        deptService.add(dept);
        return Result.success();
    }

    // 删除部门
    @DeleteMapping("/depts")
    public Result delete(@RequestParam("id") Integer deptId) {
        log.info("删除部门:id为{}的部门", deptId);
        deptService.deleteById(deptId);
        return Result.success();
    }

    // 查询所有部门
    @GetMapping("/depts")
    public Result list() {
        log.info("查询所有部门");
        List<Dept> list = deptService.findAll();
        return Result.success(list);
    }

}
