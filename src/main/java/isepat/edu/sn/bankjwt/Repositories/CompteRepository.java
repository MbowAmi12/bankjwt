package isepat.edu.sn.bankjwt.Repositories;

import isepat.edu.sn.bankjwt.Entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> { }