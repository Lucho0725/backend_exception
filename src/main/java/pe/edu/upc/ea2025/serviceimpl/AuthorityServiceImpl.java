package pe.edu.upc.ea2025.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.ea2025.entities.Authority;
import pe.edu.upc.ea2025.exceptions.IncompleteDataException;
import pe.edu.upc.ea2025.repositories.AuthorityRepository;
import pe.edu.upc.ea2025.services.AuthorityService;

@Service
public class AuthorityServiceImpl implements AuthorityService {

    @Autowired
    private AuthorityRepository authorityRepository;

    @Override
    public Authority addAuthority(Authority authority) {
        if (authority.getName()==null||authority.getName().isBlank()) {
         throw new IncompleteDataException("Authority name can not be empty");
        }
        return authorityRepository.save(authority);
    }

    @Override
    public Authority findByName(String authorityName) {
        return authorityRepository.findByName(authorityName);
    }
}
