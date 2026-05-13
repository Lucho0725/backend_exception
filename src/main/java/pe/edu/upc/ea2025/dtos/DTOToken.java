package pe.edu.upc.ea2025.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DTOToken {
    private String jwtToken;
    private Long id;
    private String authorities;

}
