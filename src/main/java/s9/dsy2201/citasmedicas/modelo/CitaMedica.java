package s9.dsy2201.citasmedicas.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "CITAS_MEDICAS")
@Getter
@Setter
@NoArgsConstructor
public class CitaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cm")
    @SequenceGenerator(name = "seq_cm", sequenceName = "SEQ_CITAS_MEDICAS", allocationSize = 1)
    @Column(name = "ID_CITA")
    private int id;

    @Column(name = "PACIENTE", nullable = false, length = 100)
    private String paciente;

    @Column(name = "ESPECIALIDAD", nullable = false, length = 100)
    private String especialidad;

    @Column(name = "FECHA_HORA", nullable = false)
    private LocalDateTime fechaHora;

    @Column(name = "ACTIVA", nullable = false)
    private boolean activa;

    public CitaMedica(int id, String paciente, String especialidad, LocalDateTime fechaHora, boolean activa) {
        this.id           = id;
        this.paciente     = paciente;
        this.especialidad = especialidad;
        this.fechaHora    = fechaHora;
        this.activa       = activa;
    }
}
