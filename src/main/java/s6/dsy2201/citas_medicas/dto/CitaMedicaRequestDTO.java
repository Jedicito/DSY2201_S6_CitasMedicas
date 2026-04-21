package s6.dsy2201.citas_medicas.dto;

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
    private Boolean       activa;   // Opcional en POST — si viene null, el servicio pone true
}