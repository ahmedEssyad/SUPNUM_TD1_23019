package com.supnum.servermanagement.service;

import com.supnum.servermanagement.model.Server;
import com.supnum.servermanagement.repository.ServerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServerService {
    
    private final ServerRepository serverRepository;
    
    @Autowired
    public ServerService(ServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }
    
    /**
     * Créer un nouveau serveur
     */
    public Server createServer(Server server) {
        if (serverRepository.existsByName(server.getName())) {
            throw new IllegalArgumentException("Un serveur avec le nom '" + server.getName() + "' existe déjà");
        }
        return serverRepository.save(server);
    }
    
    /**
     * Lister tous les serveurs
     */
    @Transactional(readOnly = true)
    public List<Server> listAllServers() {
        return serverRepository.findAll();
    }
    
    /**
     * Renommer un serveur
     */
    public Server renameServer(Long id, String newName) {
        Server server = findServerById(id);
        
        // Vérifier si le nouveau nom n'est pas déjà utilisé par un autre serveur
        Optional<Server> existingServer = serverRepository.findByName(newName);
        if (existingServer.isPresent() && !existingServer.get().getId().equals(id)) {
            throw new IllegalArgumentException("Un serveur avec le nom '" + newName + "' existe déjà");
        }
        
        server.setName(newName);
        return serverRepository.save(server);
    }
    
    /**
     * Récupérer le statut d'un serveur
     */
    @Transactional(readOnly = true)
    public Boolean getServerStatus(Long id) {
        Server server = findServerById(id);
        return server.getStatus();
    }
    
    /**
     * Démarrer un serveur (mettre son statut à true)
     */
    public Server startServer(Long id) {
        Server server = findServerById(id);
        server.setStatus(true);
        return serverRepository.save(server);
    }
    
    /**
     * Arrêter un serveur (mettre son statut à false)
     */
    public Server stopServer(Long id) {
        Server server = findServerById(id);
        server.setStatus(false);
        return serverRepository.save(server);
    }
    
    /**
     * Supprimer un serveur (un serveur en cours d'exécution ne peut pas être supprimé)
     */
    public void deleteServer(Long id) {
        Server server = findServerById(id);
        
        if (server.getStatus()) {
            throw new IllegalStateException("Impossible de supprimer le serveur '" + server.getName() + "' car il est en cours d'exécution");
        }
        
        serverRepository.delete(server);
    }
    
    /**
     * Trouver un serveur par son ID
     */
    @Transactional(readOnly = true)
    public Server findServerById(Long id) {
        return serverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Serveur avec l'ID " + id + " introuvable"));
    }
}
