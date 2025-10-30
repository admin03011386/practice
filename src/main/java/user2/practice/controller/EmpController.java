package user2.practice.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import user2.practice.pojo.Emp;
import user2.practice.pojo.Result;
import user2.practice.service.EmpService;

import java.time.LocalDate;

@Slf4j
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    // 查询所有员工
    @GetMapping("/emps/list")
    public Result list() {
        log.info("查询所有员工");
        return Result.success(empService.findAll());
    }

    // 添加员工
    @PostMapping("/emps")
    public Result add(@RequestBody Emp emp) {
        log.info("添加员工:{}", emp);
        empService.add(emp);
        return Result.success();
    }

    // 分页查询
    @GetMapping("/emps")
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        log.info("分页查询:页数为{},页面大小为{},姓名为{},性别为{},时间范围在{}到{}之间", page, size, name, gender, begin, end);
        return Result.success(empService.page(page, size, name, gender, begin, end));
    }

}
