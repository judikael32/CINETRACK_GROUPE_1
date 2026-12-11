package com.main.cinetrack.enums;

/**
 * Version linguistique d'une séance.
 * VF   : version française (doublée)
 * VO   : version originale (sous-titrée ou non)
 * VOSTFR : version originale sous-titrée en français
 */
public enum VersionLangue {
    VF,
    VO,
    VOSTFR;

    /**
     * Convertit un texte lu en base (ou saisi par l'utilisateur) en version.
     * Retourne VF si la valeur est vide ou inconnue.
     */
    public static VersionLangue depuis(String valeur) {
        if (valeur == null || valeur.trim().isEmpty()) {
            return VF;
        }
        String texte = valeur.trim().toUpperCase();
        for (VersionLangue version : values()) {
            if (version.name().equals(texte)) {
                return version;
            }
        }
        return VF;
    }
}
