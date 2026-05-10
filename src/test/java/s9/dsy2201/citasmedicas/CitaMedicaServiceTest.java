package s9.dsy2201.citasmedicas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import s9.dsy2201.citasmedicas.dto.CitaMedicaRequestDTO;
import s9.dsy2201.citasmedicas.dto.CitaMedicaResponseDTO;
import s9.dsy2201.citasmedicas.modelo.CitaMedica;
import s9.dsy2201.citasmedicas.repositorio.CitaMedicaRepository;
import s9.dsy2201.citasmedicas.servicio.CitaMedicaService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias sobre {@link CitaMedicaService}.
 *
 * Anotaciones relevantes:
 *   @ExtendWith(MockitoExtension.class) – activa el soporte de Mockito en JUnit 5
 *   @Mock                              – crea un doble del repositorio
 *   @InjectMocks                       – inyecta los mocks en el servicio
 *   @BeforeEach                        – prepara datos comunes antes de cada test
 *   @Test                              – marca el método como caso de prueba
 */
@ExtendWith(MockitoExtension.class)
class CitaMedicaServiceTest {

    @Mock
    private CitaMedicaRepository repository;

    @InjectMocks
    private CitaMedicaService service;

    private CitaMedica citaExistente;
    private LocalDateTime fecha;

    @BeforeEach
    void setUp() {
        fecha = LocalDateTime.of(2025, 6, 15, 10, 30);
        citaExistente = new CitaMedica(1, "Juan Pérez", "Cardiología", fecha, true);
    }

    @Test
    @DisplayName("obtenerTodas() retorna la lista de citas mapeada correctamente")
    void testObtenerTodas_retornaListaMapeada() {
        when(repository.findAll()).thenReturn(List.of(citaExistente));

        List<CitaMedicaResponseDTO> resultado = service.obtenerTodas();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Juan Pérez",  resultado.get(0).getPaciente());
        assertEquals("Cardiología", resultado.get(0).getEspecialidad());
        assertTrue(resultado.get(0).isActiva());
        verify(repository, times(1)).findAll();
    }

    @Test
    @DisplayName("obtenerPorId() retorna Optional vacío para un ID inexistente")
    void testObtenerPorId_retornaVacioCuandoNoExiste() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        Optional<CitaMedicaResponseDTO> resultado = service.obtenerPorId(99);

        assertTrue(resultado.isEmpty());
        verify(repository, times(1)).findById(99);
    }

    @Test
    @DisplayName("crear() asigna activa=true cuando el DTO no envía el campo")
    void testCrear_activaPorDefectoCuandoEsNull() {
        CitaMedicaRequestDTO dto = new CitaMedicaRequestDTO();
        dto.setPaciente("María López");
        dto.setEspecialidad("Dermatología");
        dto.setFechaHora(fecha);
        dto.setActiva(null);

        CitaMedica guardada = new CitaMedica(2, "María López", "Dermatología", fecha, true);
        when(repository.save(any(CitaMedica.class))).thenReturn(guardada);

        CitaMedicaResponseDTO resultado = service.crear(dto);

        assertNotNull(resultado);
        assertTrue(resultado.isActiva(), "activa debe ser true por defecto");
        assertEquals("María López",  resultado.getPaciente());
        assertEquals("Dermatología", resultado.getEspecialidad());
        verify(repository, times(1)).save(argThat(c -> c.isActiva()));
    }

    @Test
    @DisplayName("actualizar() retorna el DTO con los nuevos valores cuando el ID existe")
    void testActualizar_retornaDtoActualizadoCuandoIdExiste() {
        CitaMedicaRequestDTO dto = new CitaMedicaRequestDTO();
        dto.setPaciente("Carlos Soto");
        dto.setEspecialidad("Neurología");
        dto.setFechaHora(fecha);
        dto.setActiva(false);

        CitaMedica citaActualizada = new CitaMedica(1, "Carlos Soto", "Neurología", fecha, false);
        when(repository.findById(1)).thenReturn(Optional.of(citaExistente));
        when(repository.save(any(CitaMedica.class))).thenReturn(citaActualizada);

        Optional<CitaMedicaResponseDTO> resultado = service.actualizar(1, dto);

        assertTrue(resultado.isPresent());
        assertEquals("Carlos Soto", resultado.get().getPaciente());
        assertEquals("Neurología",  resultado.get().getEspecialidad());
        assertFalse(resultado.get().isActiva());
        verify(repository, times(1)).findById(1);
        verify(repository, times(1)).save(any(CitaMedica.class));
}

    @Test
    @DisplayName("eliminar() retorna false y no llama deleteById para un ID inexistente")
    void testEliminar_retornaFalseCuandoIdNoExiste() {
        when(repository.existsById(99)).thenReturn(false);

        boolean resultado = service.eliminar(99);

        assertFalse(resultado, "Debe retornar false para un ID inexistente");
        verify(repository, never()).deleteById(any());
    }

   
}
