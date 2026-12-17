package com.production.api.util;

import java.time.LocalDate;

public final class JourJulien {
    public static String getJourJulien(){
        LocalDate date = LocalDate.now();
        int jourJulien = date.getDayOfYear();
        return String.valueOf(jourJulien);
    }
}
