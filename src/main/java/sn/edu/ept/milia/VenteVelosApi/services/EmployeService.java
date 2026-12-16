package sn.edu.ept.milia.VenteVelosApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.VenteVelosApi.dto.EmployeSimple;
import sn.edu.ept.milia.VenteVelosApi.repositories.EmployeRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeService {

    private final EmployeRepository employeRepository;

    public List<EmployeSimple> getAllEmployes() {
        return employeRepository.findAll().stream()
                .map(EmployeSimple::from)
                .toList();
    }
}