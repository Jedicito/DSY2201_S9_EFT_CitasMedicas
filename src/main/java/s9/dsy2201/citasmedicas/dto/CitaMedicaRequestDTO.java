package s9.dsy2201.citasmedicas.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class CitaMedicaRequestDTO {

    private String        paciente;
    private String        especialidad;
    private LocalDateTime fechaHora;
    private Boolean       activa; // null en POST → se asigna true en el servicio
}
