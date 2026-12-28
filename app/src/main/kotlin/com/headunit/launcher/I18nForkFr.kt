package com.headunit.launcher

/**
 * Fork FR : les textes de l'original sans traduction française (trouvés en comparant chaque L.t de l'appli aux tables), lus en
 * dernier pour le français. À compléter après chaque fusion.
 */
internal object I18nForkFr {
    fun rows(code: String): List<Pair<String, String>> = if (code == "fr") fr else emptyList()

    private val fr = listOf(
        "Downloading {0}… {1} MB of {2} MB" to "Téléchargement de {0}… {1} Mo sur {2} Mo",
        "Horizon Nav had trouble starting, so the heaviest 3D map features are off. You can turn them back on in Settings > Light & 3D and On the map" to
            "Horizon Nav a eu du mal à démarrer : les éléments 3D les plus lourds de la carte sont coupés. Vous pouvez les rallumer dans Réglages › Lumière et 3D et Sur la carte",
        "near {0}" to "près de {0}",
        "Download failed. Tap Download again to carry on." to "Échec du téléchargement. Touchez à nouveau Télécharger pour reprendre.",
        "Couldn't check: no connection" to "Vérification impossible : pas de connexion",
        "You have the latest version" to "Vous avez la dernière version",
        "Version {0} is available" to "La version {0} est disponible",
        "Search failed: weak or no signal" to "Recherche impossible : réseau faible ou absent",
        "This key returned no turn instructions. Check it has TomTom Routing API access" to "Cette clé n'a renvoyé aucune instruction de guidage. Vérifiez qu'elle a accès à l'API Routing de TomTom",
        "No offline route" to "Pas d'itinéraire hors ligne",
        "Rerouting: weak signal, still trying…" to "Recalcul : réseau faible, nouvel essai…",
        "Reroute failed ({0}), trying again…" to "Recalcul impossible ({0}), nouvel essai…",
        "Postcode" to "Code postal",
        " · offline" to " · hors ligne",
        "Already have {0}" to "{0} déjà présent",
        "Downloading {0}…" to "Téléchargement de {0}…",
        "Required offline map file {0} could not be downloaded" to "Le fichier de carte hors ligne {0} n'a pas pu être téléchargé",
        "No places.tsv: streets and shops will not be searchable offline" to "Pas de places.tsv : rues et commerces introuvables hors ligne",
        "No map.pmtiles in this pack" to "Pas de map.pmtiles dans ce pack",
        "No postcodes.tsv in this pack" to "Pas de postcodes.tsv dans ce pack",
        "No addresses.tsv: house numbers will not be searchable offline" to "Pas d'addresses.tsv : numéros de rue introuvables hors ligne",
        "Search index ready" to "Index de recherche prêt",
        "No lamps.tsv: night map will use estimated lamps" to "Pas de lamps.tsv : lampadaires estimés sur la carte de nuit",
        "No signals.tsv: traffic lights will be fetched online instead" to "Pas de signals.tsv : les feux seront lus en ligne",
        "No offline pack installed" to "Aucun pack hors ligne installé",
        "Address" to "Adresse",
        "Downloading {0}… {1} MB" to "Téléchargement de {0}… {1} Mo",
        "Low emission zone" to "Zone à faibles émissions",
        "No zones found in the map data" to "Aucune zone dans les données de la carte",
        "Twilight" to "Crépuscule",
        "Ember" to "Braise",
        "Free space: {0}" to "Espace libre : {0}",
        "HORIZON NAV  /  UPDATE" to "HORIZON NAV  /  MISE À JOUR",
        "USA" to "États-Unis",
        "30 s" to "30 s",
    )
}
