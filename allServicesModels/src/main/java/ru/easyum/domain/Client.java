package ru.easyum.domain;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "clients")
public class Client implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Изменено с long на Long

    @Column(name = "client_name")
    private String name;

    @Column(name = "verification_status")
    @Enumerated(value = EnumType.STRING)
    private VerificationStatus verificationStatus;

    public Client() {
        this.verificationStatus = VerificationStatus.IN_PROGRESS;
    }

    public Client(Long id, String name) {
        this.id = id;
        this.name = name;
        this.verificationStatus = VerificationStatus.IN_PROGRESS;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(VerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", verificationStatus=" + verificationStatus +
                '}';
    }
}