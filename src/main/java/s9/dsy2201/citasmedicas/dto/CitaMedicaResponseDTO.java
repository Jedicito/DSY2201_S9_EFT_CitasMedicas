package s9.dsy2201.citasmedicas.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class CitaMedicaResponseDTO extends RepresentationModel<CitaMedicaResponseDTO> {

    private int           id;
    private String        paciente;
    private String        especialidad;
    private LocalDateTime fechaHora;
    private boolean       activa;

    public CitaMedicaResponseDTO(int id, String paciente, String especialidad,
                                  LocalDateTime fechaHora, boolean activa) {
        this.id           = id;
        this.paciente     = paciente;
        this.especialidad = especialidad;
        this.fechaHora    = fechaHora;
        this.activa       = activa;
    }
}
