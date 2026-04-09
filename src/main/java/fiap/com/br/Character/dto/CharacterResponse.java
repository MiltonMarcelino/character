package fiap.com.br.Character.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CharacterResponse(

        Long id,
        String name,
        String email,
        Integer age,
        String characterClass,
        Integer level,
        BigDecimal hp,
        LocalDate createdAt,
        String characterCode
) {
}