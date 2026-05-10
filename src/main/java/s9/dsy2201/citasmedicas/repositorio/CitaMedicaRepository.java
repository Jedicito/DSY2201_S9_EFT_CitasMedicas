package s9.dsy2201.citasmedicas.repositorio;

import s9.dsy2201.citasmedicas.modelo.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Integer> {

    List<CitaMedica> findByActiva(boolean activa);

    List<CitaMedica> findByEspecialidad(String especialidad);

    List<CitaMedica> findByPacienteContainingIgnoreCase(String paciente);
}
