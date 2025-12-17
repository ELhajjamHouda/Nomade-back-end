package tch.sme2d.nomde.dto;

import java.time.LocalDate;
import java.util.UUID;

public class PresenceDTO {
    private UUID id;
    private UUID employeId;
    private UUID chantierId;
    private LocalDate date;
    private Boolean present;
    private Double heuresTravaillees;
}

