package s6.dsy2201.citas_medicas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class CitaMedicaResponseDTO {

    private int           id;
    private String        paciente;
    private String        especialidad;
    private LocalDateTime fechaHora;
    private boolean       activa;
}