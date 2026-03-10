package com.example.register;

import java.util.List;
import lombok.RequiredArgsConstructor;  // ← ADD THIS
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor  // ← ADD THIS (Lombok auto-injects)
@Controller
public class EmployeeController {
    
    private final EmployeeRepository repo;  // ← REMOVE = null
    
    // Rest of your code is correct...
    
    @PostMapping("/save")
    public String save(@RequestParam String name,
                      @RequestParam Double salary,
                      @RequestParam String tech) {
        Employee e = new Employee();
        e.setName(name);
        e.setSalary(salary);
        e.setTech(tech);
        repo.save(e);
        return "redirect:/success";
    }
    
    @GetMapping("/employee/{id}")
    @ResponseBody
    public Employee findById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
    
    @GetMapping("/delete/{id}")
    @ResponseBody
    public String delete(@PathVariable Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Deleted!";  // Remove emoji if causing issues
        }
        return "Not found!";
    }
    
    @GetMapping("/tech/{tech}")
    @ResponseBody
    public List<Employee> findByTech(@PathVariable String tech) {
        return repo.findByTech(tech);
    }
    
    @GetMapping("/update")
    @ResponseBody
    public String update(@RequestParam Long id,
                        @RequestParam String name,
                        @RequestParam Double salary,
                        @RequestParam String tech) {
        Employee e = repo.findById(id).orElse(null);
        if (e != null) {
            e.setName(name);
            e.setSalary(salary);
            e.setTech(tech);
            repo.save(e);
            return "Updated!";
        }
        return "Not found!";
    }
    
    @GetMapping("/all")
    @ResponseBody
    public Iterable<Employee> getAll() {
        return repo.findAll();
    }
    
    @GetMapping("/count")
    @ResponseBody
    public String count() {
        return "Total: " + repo.count();
    }
}