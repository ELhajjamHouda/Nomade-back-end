package tch.sme2d.nomde.dto;

import tch.sme2d.nomde.entities.LogAction;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class SaisiePresenceDTO {
    private UUID chantierId;
    private LocalDate date;
    private List<PresenceItemDTO> presences;
}



