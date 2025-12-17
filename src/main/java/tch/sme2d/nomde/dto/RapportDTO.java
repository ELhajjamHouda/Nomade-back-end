package tch.sme2d.nomde.dto;

import java.time.LocalDate;
import java.util.UUID;

public class RapportDTO {
    private UUID id;
    private String type;       // HEBDOMADAIRE / MENSUEL
    private LocalDate date;
    private String urlPdf;     // lien vers fichier
}

