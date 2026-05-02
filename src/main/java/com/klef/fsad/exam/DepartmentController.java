package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/dept")
public class DepartmentController {

    @Autowired
    private DepartmentRepository repo;

    @PostMapping("/insert")
    public String insert(@RequestParam String name,
                         @RequestParam String description,
                         @RequestParam String status) {

        Department d = new Department(name, description, new Date(), status);
        repo.save(d);
        return "Inserted Successfully";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}