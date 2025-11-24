package tejas.LibraHub.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Books {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String category;

    private Double price;

    private String author;

    @ManyToOne
    private User user;


}
