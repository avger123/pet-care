package gr.hua.petcare.core.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
        name = "pets",
        indexes = {
                @Index(name = "idx_pet_owner_id", columnList = "owner_id")
        }
)
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "species", nullable = false)
    private PetSpecies species;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    private PetGender gender;

    @Column(name = "breed", length = 50)
    private String breed;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private Person owner;

    // Constructors, getters, and setters

    // No-args constructor for JPA
    public Pet(){}

    // All args Constructor
    public Pet (
            String name, PetSpecies species, PetGender gender, String breed, LocalDate birthDate, Person owner
    ) {
        this.name = name;
        this.species = species;
        this.gender = gender;
        this.breed = breed;
        this.birthDate = birthDate;
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public PetSpecies getSpecies() {
        return species;
    }

    public PetGender getGender() {
        return gender;
    }

    public String getBreed() {
        return breed;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

}
