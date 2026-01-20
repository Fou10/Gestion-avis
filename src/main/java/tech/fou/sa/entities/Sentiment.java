package tech.fou.sa.entities;

import jakarta.persistence.*;
import tech.fou.sa.enums.TypeSentiment;

@Entity
@Table(name = "SENTIMENT")
public class Sentiment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String text;
    private TypeSentiment type;
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    public Sentiment() {
    }

    public Sentiment(Integer id, String texte, TypeSentiment type, Client client) {
        this.id = id;
        this.text = texte;
        this.type = type;
        this.client = client;
    }

    public int getId() {
        return id;
    }

    public String getTexte() {
        return text;
    }

    public TypeSentiment getType() {
        return type;
    }

    public Client getClient() {
        return client;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setTexte(String texte) {
        this.text = texte;
    }

    public void setType(TypeSentiment type) {
        this.type = type;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
