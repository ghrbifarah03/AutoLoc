package tn.esprit.farahgharbissa1.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.farahgharbissa1.Domain.CategorieVehicule;
import tn.esprit.farahgharbissa1.Domain.Vehicule;
import tn.esprit.farahgharbissa1.Services.IVehiculeServices;
import tn.esprit.farahgharbissa1.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;
@Tag(name = "VehiculesFarah", description = "Gestion : véhicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("vehicules")
public class VehiculeController {
    private final IVehiculeServices iVehiculeServices;

    @PostMapping("add")
    Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return iVehiculeServices.addVehicule(vehicule);
    }

    @Operation(summary = "Lister : Véhicule")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping("{id}")
    VehiculeDTO afficherVehicule(@PathVariable Long id){
        return iVehiculeServices.getVehicule(id);
    }


    @Operation(summary = "Modifier : Véhicule")
    @PutMapping("update/{id}")
    Vehicule modifierVehicule(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return iVehiculeServices.updateVehicule(id,vehicule);
    }

    @Operation(summary = "Supprimer : Véhicule")
    @DeleteMapping("{id}")
    void supprimerVehicule(@PathVariable Long id) {
        iVehiculeServices.deleteVehicule(id);
    }

    @Operation(summary = "Lister : Les Véhicules")
    @GetMapping("getAll")
    List<Vehicule> afficherVehicules(){
        return iVehiculeServices.getAll();
    }

    @PutMapping("{idVehicule}/{idAgence}")
    Vehicule assignToVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return iVehiculeServices.assignToAgency(idVehicule,idAgence);
    }

    @PutMapping("/assignToEquipements/{idVehicule}/{idEquipement}")
    Vehicule assignToEquipements (@PathVariable Long idVehicule,@PathVariable Long idEquipement){
        return iVehiculeServices.assignToEquipments(idVehicule,idEquipement);

    }
    @PutMapping("/unassignToEquipements/{idVehicule}/{idEquipement}")
    Vehicule unassignToEquipements (@PathVariable Long idVehicule,@PathVariable Long idEquipement){
        return iVehiculeServices.unassignToEquipement(idVehicule,idEquipement);

    }
    @PutMapping("/unassignToAgence/{idVehicule}/{idAgence}")
    Vehicule unassignToVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return iVehiculeServices.unassignToAgency(idVehicule,idAgence);
    }

    @PostMapping("/addVehiculeAndEquipments/{idAgence}")
    Vehicule createVehiculeAndEquipement(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.addVehiculeAndAssignToAgence(vehicule,idAgence);
    }

    @PostMapping("addDTO")
    VehiculeDTO createVehicule(@RequestBody VehiculeDTO dto){
        return iVehiculeServices.addVehicule(dto);
    }

    @GetMapping("listbycategorie/{categorie}")
    List<Vehicule> afficherVehicules(@PathVariable CategorieVehicule categorie ){
        return iVehiculeServices.getVehiculeParCategories(categorie);
    }

    @GetMapping("listbycategorieAndTarif/{categorie}/{min}/{max}")
    List<Vehicule> afficherVehiculesParCatEtTarif(@PathVariable CategorieVehicule categorie, @PathVariable BigDecimal min, @PathVariable BigDecimal max)
    {return  iVehiculeServices.getVehiculeParCatAndTarif(categorie, min,max);}
}



