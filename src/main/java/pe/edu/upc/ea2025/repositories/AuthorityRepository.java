package pe.edu.upc.ea2025.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upc.ea2025.entities.Authority;

public interface AuthorityRepository extends JpaRepository<Authority, Long> {

    public Authority findByName(String name);

}
