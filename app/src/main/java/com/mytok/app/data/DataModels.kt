package com.mytok.app.data

import androidx.compose.runtime.Immutable

@Immutable
data class Client(
    val id: String,
    val name: String,
    val phone: String,
    val email: String
)

@Immutable
data class Vehicule(
    val id: String,
    val clientId: String,
    val immatriculation: String,
    val vin: String,
    val kilometrage: Int,
    val prochaineControleTechnique: String
)

@Immutable
data class Piece(
    val id: String,
    val reference: String,
    val designation: String,
    val prixAchat: Double,
    val marge: Double
) {
    val prixVente: Double get() = prixAchat * (1.0 + marge / 100.0)
}

@Immutable
data class OR(
    val id: String,
    val vehiculeId: String,
    val statut: String, // "En cours", "En attente", "Terminé"
    val dateCreation: Long,
    val pieces: List<Pair<Piece, Int>>,
    val tempsMainOeuvreHeures: Double,
    val tauxHoraire: Double
) {
    val totalPieces: Double get() = pieces.sumOf { it.first.prixVente * it.second }
    val totalMainOeuvre: Double get() = tempsMainOeuvreHeures * tauxHoraire
    val totalGeneral: Double get() = totalPieces + totalMainOeuvre
}

@Immutable
data class Pont(
    val id: String,
    val nom: String,
    val estOccupe: Boolean,
    val orAssocieId: String? = null
)