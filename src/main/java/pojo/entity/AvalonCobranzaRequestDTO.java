package pojo.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AvalonCobranzaRequestDTO {
    @NotBlank
    private String periodo; // formato "MM-YYYY"
}
