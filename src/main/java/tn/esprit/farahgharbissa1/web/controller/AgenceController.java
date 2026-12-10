package tn.esprit.farahgharbissa1.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.farahgharbissa1.Domain.Agence;
import tn.esprit.farahgharbissa1.Services.IAgenceServices;

import java.util.List;

@Tag(name = "AgencesFarah", description = "Gestion : agence")
@RestController
@RequiredArgsConstructor
@RequestMapping("agences")
public class AgenceController {
    private final IAgenceServices iAgenceServices;
    @PostMapping("add")
    Agence createAgencee(@RequestBody Agence agence){
        return iAgenceServices.addAgence(agence);
    }

    @Operation(summary = "Lister : Agence")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping("{id}")
    Agence afficherAgence(@PathVariable Long id){
        return iAgenceServices.getAgence(id);
    }

    @Operation(summary = "Modifier : Agence")
    @PutMapping("update/{id}")
    Agence modifierAgence(@PathVariable Long id,@RequestBody Agence agence){
        return iAgenceServices.updateAgence(id,agence);
    }

    @Operation(summary = "Delete : Agence")
    @DeleteMapping("{id}")
    void supprimerVehicule(@PathVariable Long id){
        iAgenceServices.deleteAgence(id);
    }

    @Operation(summary = "Lister : Les Agences")
    @GetMapping("getAll")
    List<Agence> afficherAgence(){
        return iAgenceServices.getAll();
    }



}
