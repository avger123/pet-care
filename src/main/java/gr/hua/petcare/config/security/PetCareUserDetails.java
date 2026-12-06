package gr.hua.petcare.config.security;

import gr.hua.petcare.core.model.PersonType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serial;
import java.util.Collection;
import java.util.List;
import java.util.Objects;


/*
 * Custom implementation of Spring Security's UserDetails.
 *
 * It stores the application-specific information required for
 * authentication and authorization without retaining a reference
 * to the JPA Person entity.
 *
 * The database ID supports resource ownership checks (e.g. clients
 * accessing only their own pets), while the person type supports
 * role-based authorization (e.g. veterinarian access to medical records).
 */

public class PetCareUserDetails implements UserDetails {

    @Serial
    private static final long serialVersionUID = 1L;

    private final Long id;
    private final String email;
    private final String encodedPassword;
    private final PersonType personType;

    public PetCareUserDetails(
            final Long id,
            final String email,
            final String encodedPassword,
            final PersonType personType
    ){
        this.id = Objects.requireNonNull(id);
        this.email = Objects.requireNonNull(email);
        this.encodedPassword = encodedPassword;
        this.personType = Objects.requireNonNull(personType);
    }

    public Long getId() {
        return id;
    }

    public PersonType getPersonType() {
        return personType;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return encodedPassword;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + personType.name()));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}