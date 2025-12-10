package tn.iteam.models;

import jakarta.persistence.*;
import lombok.*; // ✅ import des annotations Lombok
import java.time.LocalDate;

@Entity
@Table(name = "user_details")
@Data // ✅ génère automatiquement getters, setters, equals, hashCode, toString
@NoArgsConstructor // ✅ constructeur sans argument
@AllArgsConstructor // ✅ constructeur avec tous les champs
public class UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE , generator = "user_gen" )
    @SequenceGenerator(name = "user_gen" , sequenceName = "user_seq", initialValue = 1004 , allocationSize = 1)


    private Integer id;

    private String name;

    private LocalDate birthDate;
}
