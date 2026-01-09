package com.supnum.servermanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "servers")
public class Server {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Le nom du serveur est obligatoire")
    @Column(nullable = false, unique = true)
    private String name;
    
    @NotBlank(message = "L'adresse IP est obligatoire")
    @Pattern(regexp = "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$", 
             message = "L'adresse IP doit être valide")
    @Column(nullable = false, name = "ip_address")
    private String ipAddress;
    
    @NotNull(message = "Le statut est obligatoire")
    @Column(nullable = false)
    private Boolean status = false;
    
    // Constructeurs
    public Server() {
    }
    
    public Server(String name, String ipAddress, Boolean status) {
        this.name = name;
        this.ipAddress = ipAddress;
        this.status = status;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    public Boolean getStatus() {
        return status;
    }
    
    public void setStatus(Boolean status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Server{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", ipAddress='" + ipAddress + '\'' +
                ", status=" + status +
                '}';
    }
}
