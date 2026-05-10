package s9.dsy2201.citasmedicas.servicio;

import s9.dsy2201.citasmedicas.dto.CitaMedicaRequestDTO;
import s9.dsy2201.citasmedicas.dto.CitaMedicaResponseDTO;
import s9.dsy2201.citasmedicas.modelo.CitaMedica;
import s9.dsy2201.citasmedicas.repositorio.CitaMedicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CitaMedicaService {

    @Autowired
    private CitaMedicaRepository repository;

    public CitaMedicaResponseDTO convertirAResponse(CitaMedica c) {
        return new CitaMedicaResponseDTO(
                c.getId(), c.getPaciente(), c.getEspecialidad(), c.getFechaHora(), c.isActiva()
        );
    }

    public List<CitaMedicaResponseDTO> obtenerTodas() {
        return repository.findAll().stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    public Optional<CitaMedicaResponseDTO> obtenerPorId(int id) {
        return repository.findById(id).map(this::convertirAResponse);
    }

    public List<CitaMedicaResponseDTO> obtenerPorActiva(boolean activa) {
        return repository.findByActiva(activa).stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    public List<CitaMedicaResponseDTO> obtenerPorEspecialidad(String especialidad) {
        return repository.findByEspecialidad(especialidad).stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    public List<CitaMedicaResponseDTO> buscarPorPaciente(String paciente) {
        return repository.findByPacienteContainingIgnoreCase(paciente).stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    public CitaMedicaResponseDTO crear(CitaMedicaRequestDTO dto) {
        CitaMedica nueva = new CitaMedica();
        nueva.setPaciente(dto.getPaciente());
        nueva.setEspecialidad(dto.getEspecialidad());
        nueva.setFechaHora(dto.getFechaHora());
        nueva.setActiva(dto.getActiva() != null ? dto.getActiva() : true);
        return convertirAResponse(repository.save(nueva));
    }

    public Optional<CitaMedicaResponseDTO> actualizar(int id, CitaMedicaRequestDTO dto) {
        return repository.findById(id).map(c -> {
            c.setPaciente(dto.getPaciente());
            c.setEspecialidad(dto.getEspecialidad());
            c.setFechaHora(dto.getFechaHora());
            c.setActiva(dto.getActiva() != null ? dto.getActiva() : c.isActiva());
            return convertirAResponse(repository.save(c));
        });
    }

    public boolean eliminar(int id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
