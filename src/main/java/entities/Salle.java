package entities;

import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Machine> machines;

    // Constructeur par défaut (obligatoire pour Hibernate)
    public Salle() {
    }

    // Constructeur avec liste et code
    public Salle(List<Machine> machines, String code) {
        this.machines = machines;
        this.code = code;
    }

    // ✅ Constructeur ajouté pour corriger ton erreur
    public Salle(String code) {
        this.code = code;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<Machine> getMachines() {
        return machines;
    }

    public void setMachines(List<Machine> machines) {
        this.machines = machines;
    }

    @Override
    public String toString() {
        return "Salle{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", machines=" + (machines != null ? machines.size() : 0) +
                '}';
    }
}
