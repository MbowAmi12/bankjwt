package isepat.edu.sn.bankjwt.controller;

import isepat.edu.sn.bankjwt.Entity.Client;
import isepat.edu.sn.bankjwt.Entity.Compte;
import isepat.edu.sn.bankjwt.Repositories.ClientRepository;
import isepat.edu.sn.bankjwt.Repositories.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class BankController {

    private final ClientRepository clientRepo;
    private final CompteRepository compteRepo;

    @GetMapping("/client")
    public List<Client> getClients() {
        return clientRepo.findAll();
    }

    @GetMapping("/solde/{id}")
    public double getSolde(@PathVariable Long id) {
        return compteRepo.findById(id).map(Compte::getSolde).orElseThrow();
    }

    @PostMapping("/create")
    public Compte createCompte(@RequestBody Compte compte) {
        return compteRepo.save(compte);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double montant) {
        Compte from = compteRepo.findById(fromId).orElseThrow();
        Compte to = compteRepo.findById(toId).orElseThrow();
        if (from.getSolde() < montant) return "Solde insuffisant";
        from.setSolde(from.getSolde() - montant);
        to.setSolde(to.getSolde() + montant);
        compteRepo.save(from);
        compteRepo.save(to);
        return "Transfert réussi ";
    }
}
