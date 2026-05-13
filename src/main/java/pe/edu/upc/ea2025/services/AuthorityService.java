package pe.edu.upc.ea2025.services;

import pe.edu.upc.ea2025.entities.Authority;

public interface AuthorityService {

    public Authority addAuthority(Authority authority);

    public Authority findByName(String authorityName);

}
