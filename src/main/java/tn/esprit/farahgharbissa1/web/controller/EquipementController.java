package tn.esprit.farahgharbissa1.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.farahgharbissa1.Domain.Agence;
import tn.esprit.farahgharbissa1.Domain.Equipement;
import tn.esprit.farahgharbissa1.Services.IAgenceServices;
import tn.esprit.farahgharbissa1.Services.IEquipementServices;

@Tag(name = "EquipementFarah", description = "Gestion : equipement")
@RestController
@RequiredArgsConstructor
@RequestMapping("equipement")
public class EquipementController {
    private final IEquipementServices iEquipementServices;
    @PostMapping("add")
    Equipement createEquipement(@RequestBody Equipement equipement){
        return iEquipementServices.addEquipement(equipement);
    }
}

