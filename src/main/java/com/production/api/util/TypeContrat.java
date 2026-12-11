/**
 * E-PAIEMENT : Version 1.0.0, 07 Mai 2024
 *
 *   ____  _____  ______ _   _      _____ _______
 *  / __ \|  __ \|  ____| \ | |    |_   _|__   __|
 * | |  | | |__) | |__  |  \| |______| |    | |
 * | |  | |  ___/|  __| | . ` |______| |    | |
 * | |__| | |    | |____| |\  |     _| |_   | |
 *  \____/|_|    |______|_| \_|    |_____|  |_|
 *
 *
 * Ce code source est la propriete de OPEN IT.
 * Il a ete livre dans le cadre du projet e-paiement.
 *
 * Ce code ne doit en aucun cas etre modifie et ou altere sans en avoir
 * communiquer a OPEN IT a l'adresse : devs@open-it.sn.
 *
 * Tous les droits sont reserves a OPEN IT : https://www.open-it.sn
 */
package com.production.api.util;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TypeContrat {
    CDI_TEMPS_PLEIN("CDI-Temps plein"),
    CDI_TEMPS_PARTIEL("CDI-Temps partiel"),
    CDD_TEMPS_PLEIN("CDD-Temps plein"),
    CDD_TEMPS_PARTIEL("CDD-Temps partiel"),
    STAGE("Stage"),
    En_ALTERNANCE("En alternance");
    private final String value;
}
