package gr.hua.petcare.core.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "person")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "mobile_number", nullable = false, unique = true)
    private String mobileNumber;  // E164

    @Column(name = "encoded_password", nullable = false)
    private String encodedPassword; // Argon2id

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "person_type", nullable = false)
    private PersonType personType;


    // All args Constructor for creating a new Client
    public Person(String firstName, String lastName, String email, String mobileNumber, String encodedPassword) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.encodedPassword = encodedPassword;
        this.personType = PersonType.CLIENT; // Default person type for new registrations
    }

    // All args Constructor for creating a new Person with a specific person type
    public Person(String firstName, String lastName, String email, String mobileNumber, String encodedPassword, PersonType personType) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.encodedPassword = encodedPassword;
        this.personType = personType; // Allow setting person type for other roles
    }

    // No args Constructor for JPA
    public Person() {}

    // Getters
    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getEncodedPassword() { return encodedPassword; }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public PersonType getPersonType() {
        return personType;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }


    // This method is used to change the encoded password of the person. It is important to ensure that the new password is properly encoded before calling this method.
    public void changeEncodedPassword(String encodedPassword) {
        this.encodedPassword = encodedPassword;
    }



    // might add toString hashCode and equals methods if needed

}
