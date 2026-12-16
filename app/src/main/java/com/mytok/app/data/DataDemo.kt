package com.mytok.app.data

import com.mytok.app.data.Client
import com.mytok.app.data.Vehicule
import com.mytok.app.data.OrdreReparation
import com.mytok.app.data.ChecklistPoint

object DataDemo {
    val clients = listOf(
        Client("1", "Jean Dupont", "06 12 34 56 78", "jean.dupont@email.fr"),
        Client("2", "Marie Curie", "06 98 76 54 32", "marie.curie@email.fr")
    )

    val vehicules = listOf(
        Vehicule("101", "1", "AB-123-CD", "VF123456789", 45000, "2025-12-15"),
        Vehicule("102", "2", "XY-987-ZZ", "VF987654321", 12500, "2026-06-20")
    )

    val ordresReparation = listOf(
        OrdreReparation(
            id = "OR-001",
            clientId = "1",
            vehiculeId = "101",
            status = "En cours",
            totalHT = 450.0
        )
    )

    val checklist = listOf(
        ChecklistPoint("C1", "Freins", "OK", "Contrôle visuel plaquettes"),
        ChecklistPoint("C2", "Pneus", "À surveiller", "Usure prononcée train avant"),
        ChecklistPoint("C3", "Niveaux", "OK", "Huile, Lave-glace, Liquide refroidissement"),
        ChecklistPoint("C4", "Éclairage", "OK", "Feux de route et clignotants fonctionnels")
    )
}