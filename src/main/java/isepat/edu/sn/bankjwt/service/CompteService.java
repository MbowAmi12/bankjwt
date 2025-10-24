package isepat.edu.sn.bankjwt.service;

import isepat.edu.sn.bankjwt.Entity.Compte;
import isepat.edu.sn.bankjwt.Repositories.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompteService {

    private final CompteRepository compteRepository;

    public List<Compte> getAllComptes() {
        return compteRepository.findAll();
    }

    public Compte getCompteById(Long id) {
        return compteRepository.findById(id).orElseThrow(() -> new RuntimeException("Compte non trouvé"));
    }

    public Compte saveCompte(Compte compte) {
        return compteRepository.save(compte);
    }

    public void deleteCompte(Long id) {
        compteRepository.deleteById(id);
    }

    public String transfer(Long fromId, Long toId, double montant) {
        Compte from = compteRepository.findById(fromId).orElseThrow(() -> new RuntimeException("Compte source non trouvé"));
        Compte to = compteRepository.findById(toId).orElseThrow(() -> new RuntimeException("Compte destination non trouvé"));

        if (from.getSolde() < montant) {
            throw new RuntimeException("Solde insuffisant !");
        }

        from.setSolde(from.getSolde() - montant);
        to.setSolde(to.getSolde() + montant);

        compteRepository.save(from);
        compteRepository.save(to);

        return "Transfert réussi ✅";
    }
}
