package tn.esprit.farahgharbissa1.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.farahgharbissa1.Domain.Vehicule;
import tn.esprit.farahgharbissa1.web.dto.VehiculeDTO;

import javax.swing.*;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
    @Mapping(source = "immatriculation", target="immatriculation") //target identique lel esm fel DTO w source mel entity vehicule
    @Mapping(source = "marque", target="marque")
    @Mapping(source = "model", target="model")
    @Mapping(source = "categorie", target="categorie")
    @Mapping(source = "tarifJournalier", target="tarifJournalier")
    @Mapping(source = "statut", target="statut")
    @Mapping(source = "agence.nom", target="nomAgence")
    VehiculeDTO toDto(Vehicule vehicule);

    @Mapping(source = "tarifJournalier", target="tarifJournalier")
    @Mapping(target ="idVehicule" , ignore = true)
    @Mapping(target ="statut" , ignore = true)
    @Mapping(target ="equipements" , ignore = true)
    @Mapping(target ="agence" , ignore = true)
    Vehicule toEntity(VehiculeDTO dto);





}
