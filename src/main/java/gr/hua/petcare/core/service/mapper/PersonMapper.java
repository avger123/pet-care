package gr.hua.petcare.core.service.mapper;

import gr.hua.petcare.core.model.Person;
import gr.hua.petcare.core.service.model.PersonView;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {
    public PersonView convertPersonToPersonView(final Person person){
         if(person == null){
            return null;
        }
        final PersonView personView = new PersonView(
                person.getId(),
                person.getFirstName(),
                person.getLastName(),
                person.getEmail(),
                person.getMobileNumber(),
                person.getPersonType()
        );
        return personView;
    }
}

