package com.mytok.app.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.FilterAlt
import androidx.compose.material.icons.rounded.LocalCarWash
import androidx.compose.material.icons.rounded.OilBarrel
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.TireRepair
import androidx.compose.ui.graphics.vector.ImageVector

enum class SaisonPneu(val label: String) {
    ETE("Été"),
    HIVER("Hiver"),
    QUATRE_SAISONS("4 Saisons")
}

data class PneuItem(
    val id: String,
    val marque: String,
    val modele: String,
    val dimension: String,
    val saison: SaisonPneu,
    val prix: Double,
    val stock: Int,
    val adherencePluie: String,
    val consoCarburant: String,
    val bruit: Int,
    val image: String
)

enum class ServiceCategory(val label: String) {
    ENTRETIEN("Entretien & Vidange"),
    FREINAGE("Freinage & Sécurité"),
    PNEUMATIQUES("Liaison au Sol"),
    TRANSMISSION("Boîte & Moteur"),
    ESTHETIQUE("Lavage & Detailing"),
    EXPERTISE("Contrôle & Diagnostic")
}

data class GarageService(
    val id: String,
    val titre: String,
    val categorie: ServiceCategory,
    val duree: String,
    val prixTTC: Double,
    val description: String,
    val icone: ImageVector
)

enum class StatutDepannage(val label: String) {
    EN_ATTENTE("En attente dépanneuse"),
    EN_ROUTE("Dépanneur en route"),
    SUR_PLACE("Intervention en cours"),
    REMORQUE("Véhicule remorqué à l'atelier"),
    CLOTURE("Dossier clôturé")
}

data class DepannageMission(
    val id: String,
    val vehiculeClient: String,
    val immatriculation: String,
    val lieu: String,
    val motif: String,
    val camionnette: String,
    val heureDemande: String,
    val statut: StatutDepannage,
    val contactClient: String,
    val imageCamion: String,
    val urgenceNiveau: String = "Haute"
)

enum class TypeBoite(val label: String) {
    MANUELLE("Manuelle"),
    AUTOMATIQUE("Automatique")
}

data class VehiculeLocation(
    val id: String,
    val modele: String,
    val categorie: String,
    val prixJour: Double,
    val caution: Double,
    val boite: TypeBoite,
    val kmInclus: Int,
    val disponible: Boolean,
    val image: String
)

data class VehiculeOccasion(
    val id: String,
    val marqueModele: String,
    val annee: Int,
    val kilometrage: Int,
    val carburant: String,
    val prix: Double,
    val garantie: String,
    val boite: TypeBoite,
    val image: String
)

object ExtensionsDemoData {

    val pneusList: List<PneuItem> = listOf(
        PneuItem(
            id = "PNEU-01",
            marque = "Michelin",
            modele = "Pilot Sport 5",
            dimension = "225/45 R17 94Y",
            saison = SaisonPneu.ETE,
            prix = 124.50,
            stock = 14,
            adherencePluie = "A",
            consoCarburant = "C",
            bruit = 71,
            image = "https://images.unsplash.com/photo-1578844251758-2f71da64c96f?auto=format&fit=crop&w=600&q=80"
        ),
        PneuItem(
            id = "PNEU-02",
            marque = "Continental",
            modele = "WinterContact TS 870",
            dimension = "205/55 R16 91H",
            saison = SaisonPneu.HIVER,
            prix = 108.90,
            stock = 8,
            adherencePluie = "B",
            consoCarburant = "B",
            bruit = 70,
            image = "https://images.unsplash.com/photo-1580273916550-e323be2ae537?auto=format&fit=crop&w=600&q=80"
        ),
        PneuItem(
            id = "PNEU-03",
            marque = "Goodyear",
            modele = "Vector 4Seasons Gen-3",
            dimension = "215/60 R17 96H",
            saison = SaisonPneu.QUATRE_SAISONS,
            prix = 139.00,
            stock = 10,
            adherencePluie = "B",
            consoCarburant = "C",
            bruit = 70,
            image = "https://images.unsplash.com/photo-1543465077-db45d34b88a5?auto=format&fit=crop&w=600&q=80"
        ),
        PneuItem(
            id = "PNEU-04",
            marque = "Pirelli",
            modele = "P Zero PZ4",
            dimension = "245/40 R18 97Y",
            saison = SaisonPneu.ETE,
            prix = 168.00,
            stock = 6,
            adherencePluie = "A",
            consoCarburant = "C",
            bruit = 72,
            image = "https://images.unsplash.com/photo-1606577924006-27d39b132ae2?auto=format&fit=crop&w=600&q=80"
        ),
        PneuItem(
            id = "PNEU-05",
            marque = "Bridgestone",
            modele = "Blizzak LM005",
            dimension = "225/50 R17 98V",
            saison = SaisonPneu.HIVER,
            prix = 142.20,
            stock = 12,
            adherencePluie = "A",
            consoCarburant = "C",
            bruit = 71,
            image = "https://images.unsplash.com/photo-1613214149922-f1809c99b414?auto=format&fit=crop&w=600&q=80"
        ),
        PneuItem(
            id = "PNEU-06",
            marque = "Hankook",
            modele = "Kinergy 4S2 H750",
            dimension = "195/65 R15 91H",
            saison = SaisonPneu.QUATRE_SAISONS,
            prix = 79.50,
            stock = 16,
            adherencePluie = "B",
            consoCarburant = "C",
            bruit = 71,
            image = "https://images.unsplash.com/photo-1581092160607-ee22621dd758?auto=format&fit=crop&w=600&q=80"
        )
    )

    val servicesList: List<GarageService> = listOf(
        GarageService(
            id = "SRV-01",
            titre = "Vidange Complète & Remplacement Filtres",
            categorie = ServiceCategory.ENTRETIEN,
            duree = "1h15",
            prixTTC = 149.00,
            description = "Huile 5W30/0W20 homologuée constructeur, filtre à huile, filtre à air, filtre habitacle et 35 points de contrôle.",
            icone = Icons.Rounded.OilBarrel
        ),
        GarageService(
            id = "SRV-02",
            titre = "Vidange & Rinçage Boîte Automatique",
            categorie = ServiceCategory.TRANSMISSION,
            duree = "2h30",
            prixTTC = 389.00,
            description = "Purge dynamique sous pression avec station ATF, crépine neuve, réapprentissage électronique des passages de vitesses.",
            icone = Icons.Rounded.Build
        ),
        GarageService(
            id = "SRV-03",
            titre = "Remplacement Plaquettes & Disques Avant",
            categorie = ServiceCategory.FREINAGE,
            duree = "1h30",
            prixTTC = 229.00,
            description = "Disques ventilés haute performance et plaquettes céramique à faible émission de poussière, purge liquide DOT4.",
            icone = Icons.Rounded.Security
        ),
        GarageService(
            id = "SRV-04",
            titre = "Géométrie Laser & Parallélisme 3D",
            categorie = ServiceCategory.PNEUMATIQUES,
            duree = "0h45",
            prixTTC = 89.00,
            description = "Alignement millimétrique des 4 roues par caméras haute résolution pour réduire l'usure asymétrique des pneus.",
            icone = Icons.Rounded.TireRepair
        ),
        GarageService(
            id = "SRV-05",
            titre = "Lavage Intégral Pro & Traitement Céramique",
            categorie = ServiceCategory.ESTHETIQUE,
            duree = "2h00",
            prixTTC = 119.00,
            description = "Nettoyage vapeur antibactérien de l'habitacle, shampouinage sièges, décontamination carrosserie et cire céramique brillante.",
            icone = Icons.Rounded.LocalCarWash
        ),
        GarageService(
            id = "SRV-06",
            titre = "Diagnostic Électronique & Pré-Contrôle",
            categorie = ServiceCategory.EXPERTISE,
            duree = "1h00",
            prixTTC = 79.00,
            description = "Scan global calculateurs OBD2, rapport de santé batterie 12V/HV, contrôle pollution et test des liaisons au sol.",
            icone = Icons.Rounded.Speed
        )
    )

    val depannageList: List<DepannageMission> = listOf(
        DepannageMission(
            id = "SOS-8941",
            vehiculeClient = "Peugeot 3008 GT BlueHDi",
            immatriculation = "FX-412-MK",
            lieu = "A6 sortie 14 - Aire de Chilly-Mazarin",
            motif = "Panne système injection / Arrêt moteur urgence",
            camionnette = "Plateau SOS Master 01 (Équipage Luc)",
            heureDemande = "Il y a 18 min",
            statut = StatutDepannage.EN_ROUTE,
            contactClient = "06 78 45 12 90 (M. Dupuis)",
            imageCamion = "https://images.unsplash.com/photo-1586191582056-a151b7ef38f1?auto=format&fit=crop&w=600&q=80",
            urgenceNiveau = "Très Urgente (Autoroute)"
        ),
        DepannageMission(
            id = "SOS-8940",
            vehiculeClient = "Renault Megane E-Tech",
            immatriculation = "GH-923-TR",
            lieu = "Parking Centre Commercial Vélizy 2, Niveau -1",
            motif = "Batterie auxiliaire déchargée, frein à main bloqué",
            camionnette = "Fourgon Atelier SOS 02 (Équipage Sarah)",
            heureDemande = "Il y a 42 min",
            statut = StatutDepannage.SUR_PLACE,
            contactClient = "07 65 11 88 34 (Mme Martin)",
            imageCamion = "https://images.unsplash.com/photo-1544620347-c4fd4a3d5957?auto=format&fit=crop&w=600&q=80",
            urgenceNiveau = "Moyenne"
        ),
        DepannageMission(
            id = "SOS-8938",
            vehiculeClient = "BMW Série 3 Touring",
            immatriculation = "EK-554-AZ",
            lieu = "D912 km 18 - Carrefour des Chênes",
            motif = "Éclatement pneu avant droit suite nid de poule",
            camionnette = "Plateau SOS Master 03 (Équipage Thomas)",
            heureDemande = "Il y a 1h15",
            statut = StatutDepannage.REMORQUE,
            contactClient = "06 14 32 99 01 (M. Leroy)",
            imageCamion = "https://images.unsplash.com/photo-1617814076367-b759c7d7e738?auto=format&fit=crop&w=600&q=80",
            urgenceNiveau = "Atelier Rejoint"
        )
    )

    val locationList: List<VehiculeLocation> = listOf(
        VehiculeLocation(
            id = "LOC-101",
            modele = "Renault Clio V TCe 90 Techno",
            categorie = "Citadine Polyvalente",
            prixJour = 42.00,
            caution = 800.00,
            boite = TypeBoite.MANUELLE,
            kmInclus = 200,
            disponible = true,
            image = "https://images.unsplash.com/photo-1541899481282-d53bffe3c35d?auto=format&fit=crop&w=600&q=80"
        ),
        VehiculeLocation(
            id = "LOC-102",
            modele = "Peugeot 2008 PureTech 130 EAT8",
            categorie = "Crossover Compact",
            prixJour = 59.00,
            caution = 1000.00,
            boite = TypeBoite.AUTOMATIQUE,
            kmInclus = 250,
            disponible = true,
            image = "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?auto=format&fit=crop&w=600&q=80"
        ),
        VehiculeLocation(
            id = "LOC-103",
            modele = "Volkswagen Golf 8 eTSI DSG7",
            categorie = "Berline Compacte",
            prixJour = 69.00,
            caution = 1200.00,
            boite = TypeBoite.AUTOMATIQUE,
            kmInclus = 300,
            disponible = false,
            image = "https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&w=600&q=80"
        ),
        VehiculeLocation(
            id = "LOC-104",
            modele = "Renault Trafic Grand Confort 2.0 dCi",
            categorie = "Utilitaire Déménagement (6m³)",
            prixJour = 79.00,
            caution = 1500.00,
            boite = TypeBoite.MANUELLE,
            kmInclus = 150,
            disponible = true,
            image = "https://images.unsplash.com/photo-1563720223185-11003d516935?auto=format&fit=crop&w=600&q=80"
        )
    )

    val occasionList: List<VehiculeOccasion> = listOf(
        VehiculeOccasion(
            id = "OCC-501",
            marqueModele = "Audi A3 Sportback 35 TFSI S-Line",
            annee = 2022,
            kilometrage = 34500,
            carburant = "Essence Micro-Hybride",
            prix = 27900.00,
            garantie = "12 mois Atelier Pro Totale",
            boite = TypeBoite.AUTOMATIQUE,
            image = "https://images.unsplash.com/photo-1603584173870-7f23fdae1b7a?auto=format&fit=crop&w=600&q=80"
        ),
        VehiculeOccasion(
            id = "OCC-502",
            marqueModele = "Mercedes-Benz Classe A 200d AMG Line",
            annee = 2021,
            kilometrage = 48200,
            carburant = "Diesel Euro 6d",
            prix = 29400.00,
            garantie = "24 mois Label Étoile",
            boite = TypeBoite.AUTOMATIQUE,
            image = "https://images.unsplash.com/photo-1618843479313-40f8afb4b4d8?auto=format&fit=crop&w=600&q=80"
        ),
        VehiculeOccasion(
            id = "OCC-503",
            marqueModele = "Toyota Yaris Cross Hybrid 116 Trail",
            annee = 2023,
            kilometrage = 18900,
            carburant = "Hybride Essence",
            prix = 22800.00,
            garantie = "36 mois Constructeur actif",
            boite = TypeBoite.AUTOMATIQUE,
            image = "https://images.unsplash.com/photo-1590362891988-f778047831d0?auto=format&fit=crop&w=600&q=80"
        ),
        VehiculeOccasion(
            id = "OCC-504",
            marqueModele = "Volkswagen Tiguan 2.0 TDI 150 R-Line",
            annee = 2020,
            kilometrage = 67300,
            carburant = "Diesel",
            prix = 26500.00,
            garantie = "12 mois Pièces & MO",
            boite = TypeBoite.AUTOMATIQUE,
            image = "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?auto=format&fit=crop&w=600&q=80"
        )
    )
}
