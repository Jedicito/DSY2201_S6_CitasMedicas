package s6.dsy2201.citas_medicas.controlador;

import s6.dsy2201.citas_medicas.dto.CitaMedicaRequestDTO;
import s6.dsy2201.citas_medicas.dto.CitaMedicaResponseDTO;
import s6.dsy2201.citas_medicas.servicio.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaMedicaController {

    @Autowired
    private CitaMedicaService service;

    // GET /api/citas → 200 OK
    @GetMapping
    public ResponseEntity<List<CitaMedicaResponseDTO>> obtenerTodas() {
        return ResponseEntity.ok(service.obtenerTodas());
    }

    // GET /api/citas/{id} → 200 OK  o  404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<CitaMedicaResponseDTO> obtenerPorId(@PathVariable int id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/citas/activa/{activa} → 200 OK  (true o false)
    @GetMapping("/activa/{activa}")
    public ResponseEntity<List<CitaMedicaResponseDTO>> obtenerPorActiva(@PathVariable boolean activa) {
        return ResponseEntity.ok(service.obtenerPorActiva(activa));
    }

    // GET /api/citas/especialidad/{especialidad} → 200 OK
    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<CitaMedicaResponseDTO>> obtenerPorEspecialidad(@PathVariable String especialidad) {
        return ResponseEntity.ok(service.obtenerPorEspecialidad(especialidad));
    }

    // GET /api/citas/buscar/{paciente} → 200 OK
    @GetMapping("/buscar/{paciente}")
    public ResponseEntity<List<CitaMedicaResponseDTO>> buscarPorPaciente(@PathVariable String paciente) {
        return ResponseEntity.ok(service.buscarPorPaciente(paciente));
    }

    // POST /api/citas → 201 Created
    @PostMapping
    public ResponseEntity<CitaMedicaResponseDTO> crear(@RequestBody CitaMedicaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }

    // PUT /api/citas/{id} → 200 OK  o  404 Not Found
    @PutMapping("/{id}")
    public ResponseEntity<CitaMedicaResponseDTO> actualizar(@PathVariable int id,
                                                             @RequestBody CitaMedicaRequestDTO dto) {
        return service.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/citas/{id} → 204 No Content (sin body)  o  404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (service.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}