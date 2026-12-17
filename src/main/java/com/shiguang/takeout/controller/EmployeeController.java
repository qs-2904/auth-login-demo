package com.shiguang.takeout.controller;

import com.shiguang.takeout.common.Result;
import com.shiguang.takeout.entity.Employee;
import com.shiguang.takeout.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 管理端账号创建接口
 *
 * 这就是管理端的「注册」入口：由已登录的管理员在后台新增一个员工账号。
 * 和用户端的自助注册不同 —— 管理端不允许自己注册自己，
 * 只能由已有管理员开通，这是权限上的基本要求。
 *
 * 这个接口需要令牌（不在 excludePathPatterns 里），
 * 所以它也顺带演示了「带令牌才能调用受保护接口」。
 */
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * 新增员工账号
     *
     * 请求体示例：
     * {
     *   "username": "wangwu",
     *   "password": "123456",
     *   "name": "王五",
     *   "phone": "13800000002",
     *   "role": "EMPLOYEE"
     * }
     */
    @PostMapping("/employee")
    public Result<Void> save(@RequestBody Employee employee) {
        employeeService.save(employee);
        return Result.success("账号创建成功", null);
    }

    /**
     * 根据 ID 查询员工信息
     *
     * 请求示例：GET /admin/employee/3
     * 返回：{ "code": 200, "msg": "操作成功", "data": { ... "password": null ... } }
     *
     * 类上的 @RequestMapping("/admin") + 方法上的 /employee/{id} 拼成完整路径；
     * {id} 占位符由 @PathVariable 绑定到参数 Long id。
     *
     * 返回里 password 是 null —— Service 查出员工后已经把密码哈希抹掉了，
     * 哈希值属于敏感信息，不能随接口下发。
     */
    @GetMapping("/employee/{id}")
    public Result<Employee> getById(@PathVariable Long id) {
        return Result.success(employeeService.getById(id));
    }

    /**
     * 按条件查询员工列表（两个参数都可选）
     *
     * 四种情况：
     *   ① 都不传        → GET /admin/employees          → 不生成 where，全查
     *   ② 只传 name     → GET /admin/employees?name=王   → 只拼 name like '%王%'
     *   ③ 只传 status   → GET /admin/employees?status=1  → 只拼 status = 1
     *   ④ 两个都传      → GET /admin/employees?name=王&status=1 → 两个条件同时生效
     *
     * required = false 让不传参数时绑定为 null，Mapper XML 里的 <if> 据此决定是否拼条件。
     */
    @GetMapping("/employees")
    public Result<List<Employee>> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status) {
        return Result.success(employeeService.list(name, status));
    }

    /**
     * 批量停用员工账号
     *
     * 请求示例：PUT /admin/employees/disable
     * 请求体（JSON 数组）：[2, 3]
     * 返回：{ "code": 200, "msg": "成功停用 2 个账号", "data": null }
     *
     * @RequestBody 把 JSON 数组直接绑定成 List&lt;Long&gt;；
     * 一次请求里对所有 id 统一置 status=0，被停用的账号下次登录会被拦下。
     */
    @PutMapping("/employees/disable")
    public Result<Void> disable(@RequestBody List<Long> ids) {
        int count = employeeService.disable(ids);
        return Result.success("成功停用 " + count + " 个账号", null);
    }
}
