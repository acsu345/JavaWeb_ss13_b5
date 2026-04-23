package ss13.Bai05.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ss13.Bai05.model.Prescription;
import ss13.Bai05.service.PrescriptionService;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "prescription/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Prescription prescription, Model model) {
        try {
            service.save(prescription);
            return "redirect:/prescriptions";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "prescription/form";
        }
    }

    @GetMapping("/search")
    public String search(@RequestParam String code, Model model) {
        model.addAttribute("list", service.search(code));
        return "prescription/list";
    }
}