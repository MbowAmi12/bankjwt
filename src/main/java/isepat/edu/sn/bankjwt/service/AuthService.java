package isepat.edu.sn.bankjwt.service;

import isepat.edu.sn.bankjwt.Entity.Client;
import isepat.edu.sn.bankjwt.Entity.Role;
import isepat.edu.sn.bankjwt.Repositories.ClientRepository;
import isepat.edu.sn.bankjwt.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final ClientRepository clientRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    // Enregistrement d’un nouveau client
    public String register(Client client) {
        client.setPassword(passwordEncoder.encode(client.getPassword()));

        if (client.getRole() == null) {
            client.setRole(Role.USER); // Rôle par défaut
        }

        clientRepository.save(client);

        // Génération du token JWT pour ce client
        return jwtService.generateToken((UserDetails) client);
    }

    // Authentification d’un client existant
    public String authenticate(String email, String password) {
        // Vérification des identifiants
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        // Récupération du client par email
        Client client = clientRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Retourne un token JWT valide
        return jwtService.generateToken(client);
    }
}
