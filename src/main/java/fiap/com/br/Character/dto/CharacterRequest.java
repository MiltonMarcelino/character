package fiap.com.br.Character.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CharacterRequest(

        @NotBlank(message = "Nome é obrigatório")
        @Size(min = 3, max = 50, message = "Nome deve ter entre 3 e 50 caracteres")
        String name,

        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido")
        String email,

        @NotNull(message = "Idade é obrigatória")
        @Min(value = 12, message = "Idade mínima é 12")
        @Max(value = 120, message = "Idade máxima é 120")
        Integer age,

        @NotBlank(message = "Classe é obrigatória")
        @Pattern(
                regexp = "Warrior|Mage|Rogue|Paladin|Archer",
                message = "Classe deve ser Warrior, Mage, Rogue, Paladin ou Archer"
        )
        String characterClass,

        @NotNull(message = "Level é obrigatório")
        @Min(value = 1, message = "Level mínimo é 1")
        @Max(value = 100, message = "Level máximo é 100")
        Integer level,

        @NotNull(message = "HP é obrigatório")
        @DecimalMin(value = "0.0", message = "HP não pode ser negativo")
        BigDecimal hp,

        @NotNull(message = "Data é obrigatória")
        @PastOrPresent(message = "Data não pode ser futura")
        LocalDate createdAt,

        @NotBlank(message = "CharacterCode é obrigatório")
        @Pattern(
                regexp = "CHAR-\\d{4}",
                message = "Formato deve ser CHAR-1234"
        )
        String characterCode
) {

}