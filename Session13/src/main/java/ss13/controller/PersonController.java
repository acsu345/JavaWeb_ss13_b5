package ss13.controller;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ss13.repository.IPersonRepository;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class PersonController {
    private final IPersonRepository personRepository;

//    Hien thi danh sach
    @GetMapping
    public String home(Model model){
        model.addAttribute("person", personRepository.findAll());
        return "person-list";
    }

    @GetMapping("/add")
    public String viewAdd(){
        return "person-form";
    }


}
