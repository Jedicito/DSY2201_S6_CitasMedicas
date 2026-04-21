package s6.dsy2201.citas_medicas.repositorio;

import s6.dsy2201.citas_medicas.modelo.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Integer> {

    List<CitaMedica> findByActiva(boolean activa);

    List<CitaMedica> findByEspecialidad(String especialidad);

    List<CitaMedica> findByPacienteContainingIgnoreCase(String paciente);
}