package s9.dsy2201.citasmedicas.controlador;

import s9.dsy2201.citasmedicas.dto.CitaMedicaRequestDTO;
import s9.dsy2201.citasmedicas.dto.CitaMedicaResponseDTO;
import s9.dsy2201.citasmedicas.servicio.CitaMedicaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/citas")
public class CitaMedicaController {

    @Autowired
    private CitaMedicaService service;

    private CitaMedicaResponseDTO agregarLinks(CitaMedicaResponseDTO dto) {
        int id = dto.getId();
        dto.add(linkTo(methodOn(CitaMedicaController.class).obtenerPorId(id)).withSelfRel());
        dto.add(linkTo(methodOn(CitaMedicaController.class).obtenerTodas()).withRel("citas"));
        dto.add(linkTo(methodOn(CitaMedicaController.class).actualizar(id, null)).withRel("actualizar"));
        dto.add(linkTo(methodOn(CitaMedicaController.class).eliminar(id)).withRel("eliminar"));
        return dto;
    }

    // GET /api/citas → 200 OK
    @GetMapping
    public ResponseEntity<CollectionModel<CitaMedicaResponseDTO>> obtenerTodas() {
        List<CitaMedicaResponseDTO> lista = service.obtenerTodas().stream()
                .map(this::agregarLinks).toList();
        Link self = linkTo(methodOn(CitaMedicaController.class).obtenerTodas()).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(lista, self));
    }

    // GET /api/citas/{id} → 200 OK | 404
    @GetMapping("/{id}")
    public ResponseEntity<CitaMedicaResponseDTO> obtenerPorId(@PathVariable int id) {
        return service.obtenerPorId(id)
                .map(this::agregarLinks)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/citas/activa/{activa} → 200 OK
    @GetMapping("/activa/{activa}")
    public ResponseEntity<CollectionModel<CitaMedicaResponseDTO>> obtenerPorActiva(
            @PathVariable boolean activa) {
        List<CitaMedicaResponseDTO> lista = service.obtenerPorActiva(activa).stream()
                .map(this::agregarLinks).toList();
        Link self = linkTo(methodOn(CitaMedicaController.class).obtenerPorActiva(activa)).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(lista, self));
    }

    // GET /api/citas/especialidad/{especialidad} → 200 OK
    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<CollectionModel<CitaMedicaResponseDTO>> obtenerPorEspecialidad(
            @PathVariable String especialidad) {
        List<CitaMedicaResponseDTO> lista = service.obtenerPorEspecialidad(especialidad).stream()
                .map(this::agregarLinks).toList();
        Link self = linkTo(methodOn(CitaMedicaController.class).obtenerPorEspecialidad(especialidad)).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(lista, self));
    }

    // GET /api/citas/buscar/{paciente} → 200 OK
    @GetMapping("/buscar/{paciente}")
    public ResponseEntity<CollectionModel<CitaMedicaResponseDTO>> buscarPorPaciente(
            @PathVariable String paciente) {
        List<CitaMedicaResponseDTO> lista = service.buscarPorPaciente(paciente).stream()
                .map(this::agregarLinks).toList();
        Link self = linkTo(methodOn(CitaMedicaController.class).buscarPorPaciente(paciente)).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(lista, self));
    }

    // POST /api/citas → 201 Created
    @PostMapping
    public ResponseEntity<CitaMedicaResponseDTO> crear(@RequestBody CitaMedicaRequestDTO dto) {
        CitaMedicaResponseDTO creada = agregarLinks(service.crear(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // PUT /api/citas/{id} → 200 OK | 404
    @PutMapping("/{id}")
    public ResponseEntity<CitaMedicaResponseDTO> actualizar(@PathVariable int id,
                                                             @RequestBody CitaMedicaRequestDTO dto) {
        return service.actualizar(id, dto)
                .map(this::agregarLinks)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/citas/{id} → 204 No Content | 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (service.eliminar(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}
