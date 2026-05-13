package pe.edu.upc.ea2025.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DTOUser {
    private Long id;
    private String username;
    private String password;
    private String authorities;


}
