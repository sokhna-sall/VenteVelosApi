package sn.edu.ept.milia.VenteVelosApi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.VenteVelosApi.dto.EmployeSimple;
import sn.edu.ept.milia.VenteVelosApi.services.EmployeService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final EmployeService employeService;

    @GetMapping
    public List<EmployeSimple> getAll() {
        return employeService.getAllEmployes();
    }
}
