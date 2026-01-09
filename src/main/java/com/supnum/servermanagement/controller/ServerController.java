package com.supnum.servermanagement.controller;

import com.supnum.servermanagement.model.Server;
import com.supnum.servermanagement.service.ServerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@Tag(name = "Server Management", description = "API pour la gestion et le monitoring des serveurs")
public class ServerController {
    
    private final ServerService serverService;
    
    @Autowired
    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }
    
    @Operation(summary = "Créer un nouveau serveur", 
               description = "Crée un nouveau serveur avec les informations fournies")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Serveur créé avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
        @ApiResponse(responseCode = "400", description = "Données invalides ou serveur avec le même nom existe déjà")
    })
    @PostMapping
    public ResponseEntity<Server> createServer(@Valid @RequestBody Server server) {
        Server createdServer = serverService.createServer(server);
        return new ResponseEntity<>(createdServer, HttpStatus.CREATED);
    }
    
    @Operation(summary = "Lister tous les serveurs",
               description = "Retourne la liste de tous les serveurs enregistrés")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des serveurs récupérée avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class)))
    })
    @GetMapping
    public ResponseEntity<List<Server>> listAllServers() {
        List<Server> servers = serverService.listAllServers();
        return ResponseEntity.ok(servers);
    }
    
    @Operation(summary = "Renommer un serveur",
               description = "Renomme un serveur existant avec un nouvel ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Serveur renommé avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
        @ApiResponse(responseCode = "400", description = "ID invalide ou nouveau nom déjà utilisé"),
        @ApiResponse(responseCode = "404", description = "Serveur introuvable")
    })
    @PutMapping("/{id}/rename")
    public ResponseEntity<Server> renameServer(
            @Parameter(description = "ID du serveur à renommer") @PathVariable Long id,
            @Parameter(description = "Nouveau nom du serveur") @RequestParam String newName) {
        Server updatedServer = serverService.renameServer(id, newName);
        return ResponseEntity.ok(updatedServer);
    }
    
    @Operation(summary = "Récupérer le statut d'un serveur",
               description = "Retourne le statut (true = démarré, false = arrêté) d'un serveur")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Statut récupéré avec succès"),
        @ApiResponse(responseCode = "404", description = "Serveur introuvable")
    })
    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(
            @Parameter(description = "ID du serveur") @PathVariable Long id) {
        Boolean status = serverService.getServerStatus(id);
        return ResponseEntity.ok(status);
    }
    
    @Operation(summary = "Démarrer un serveur",
               description = "Met le statut d'un serveur à true (démarré)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Serveur démarré avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
        @ApiResponse(responseCode = "404", description = "Serveur introuvable")
    })
    @PutMapping("/{id}/start")
    public ResponseEntity<Server> startServer(
            @Parameter(description = "ID du serveur à démarrer") @PathVariable Long id) {
        Server server = serverService.startServer(id);
        return ResponseEntity.ok(server);
    }
    
    @Operation(summary = "Arrêter un serveur",
               description = "Met le statut d'un serveur à false (arrêté)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Serveur arrêté avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
        @ApiResponse(responseCode = "404", description = "Serveur introuvable")
    })
    @PutMapping("/{id}/stop")
    public ResponseEntity<Server> stopServer(
            @Parameter(description = "ID du serveur à arrêter") @PathVariable Long id) {
        Server server = serverService.stopServer(id);
        return ResponseEntity.ok(server);
    }
    
    @Operation(summary = "Supprimer un serveur",
               description = "Supprime un serveur. Un serveur en cours d'exécution ne peut pas être supprimé.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Serveur supprimé avec succès"),
        @ApiResponse(responseCode = "400", description = "Impossible de supprimer un serveur en cours d'exécution"),
        @ApiResponse(responseCode = "404", description = "Serveur introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(
            @Parameter(description = "ID du serveur à supprimer") @PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "Récupérer un serveur par ID",
               description = "Retourne les détails complets d'un serveur")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Serveur récupéré avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
        @ApiResponse(responseCode = "404", description = "Serveur introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Server> getServerById(
            @Parameter(description = "ID du serveur") @PathVariable Long id) {
        Server server = serverService.findServerById(id);
        return ResponseEntity.ok(server);
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
    
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleIllegalStateException(IllegalStateException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
