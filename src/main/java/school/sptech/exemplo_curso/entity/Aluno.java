package school.sptech.exemplo_curso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Setter
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String ra;
    private  String nome;


    /*
       @OneToOne -> um para um...
       @OneToMany -> um para muitos...
       @ManyToOne -> muitos para um...
       @ManyToMany -> muitos para muitos...
    */
    @ManyToOne
    private Curso curso;
}
