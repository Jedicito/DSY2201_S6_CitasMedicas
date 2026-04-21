package s6.dsy2201.citas_medicas.servicio;

import s6.dsy2201.citas_medicas.dto.CitaMedicaRequestDTO;
import s6.dsy2201.citas_medicas.dto.CitaMedicaResponseDTO;
import s6.dsy2201.citas_medicas.modelo.CitaMedica;
import s6.dsy2201.citas_medicas.repositorio.CitaMedicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CitaMedicaService {

    @Autowired
    private CitaMedicaRepository repository;

    // ── Conversión entidad → ResponseDTO ──────────────────────────────────────
    private CitaMedicaResponseDTO convertirAResponse(CitaMedica c) {
        return new CitaMedicaResponseDTO(
                c.getId(), c.getPaciente(), c.getEspecialidad(), c.getFechaHora(), c.isActiva()
        );
    }

    // ── GET todos ─────────────────────────────────────────────────────────────
    public List<CitaMedicaResponseDTO> obtenerTodas() {
        return repository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    // ── GET por id ────────────────────────────────────────────────────────────
    public Optional<CitaMedicaResponseDTO> obtenerPorId(int id) {
        return repository.findById(id).map(this::convertirAResponse);
    }

    // ── GET activas o inactivas ───────────────────────────────────────────────
    public List<CitaMedicaResponseDTO> obtenerPorActiva(boolean activa) {
        return repository.findByActiva(activa)
                .stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    // ── GET por especialidad ──────────────────────────────────────────────────
    public List<CitaMedicaResponseDTO> obtenerPorEspecialidad(String especialidad) {
        return repository.findByEspecialidad(especialidad)
                .stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    // ── GET buscar por paciente ───────────────────────────────────────────────
    public List<CitaMedicaResponseDTO> buscarPorPaciente(String paciente) {
        return repository.findByPacienteContainingIgnoreCase(paciente)
                .stream()
                .map(this::convertirAResponse)
                .collect(Collectors.toList());
    }

    // ── POST ──────────────────────────────────────────────────────────────────
    public CitaMedicaResponseDTO crear(CitaMedicaRequestDTO dto) {
        CitaMedica nueva = new CitaMedica();
        nueva.setPaciente(dto.getPaciente());
        nueva.setEspecialidad(dto.getEspecialidad());
        nueva.setFechaHora(dto.getFechaHora());
        // activa es true por defecto si no viene en el body
        nueva.setActiva(dto.getActiva() != null ? dto.getActiva() : true);
        return convertirAResponse(repository.save(nueva));
    }

    // ── PUT ───────────────────────────────────────────────────────────────────
    public Optional<CitaMedicaResponseDTO> actualizar(int id, CitaMedicaRequestDTO dto) {
        return repository.findById(id).map(c -> {
            c.setPaciente(dto.getPaciente());
            c.setEspecialidad(dto.getEspecialidad());
            c.setFechaHora(dto.getFechaHora());
            c.setActiva(dto.getActiva() != null ? dto.getActiva() : c.isActiva());
            return convertirAResponse(repository.save(c));
        });
    }

    // ── DELETE ────────────────────────────────────────────────────────────────
    public boolean eliminar(int id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}