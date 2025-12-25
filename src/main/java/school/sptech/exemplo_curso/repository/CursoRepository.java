package school.sptech.exemplo_curso.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import school.sptech.exemplo_curso.entity.Curso;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Integer> {

    /*
    *
    * 1 - Buscadores dinamicos(Jpa query methods)
    * 2 - JPQL @Query
    * 3-  Specification
    * 4-  query native
    * */
    //JPQL - Java persistece Query Language
    @Query("SELECT COALESCE(AVG(c.preco),0) FROM Curso c")
    Double buscarMedia();


    @Query("SELECT c FROM Curso c WHERE c.preco < :valor")
    List<Curso> buscarCursosComValorMenorQue(Double valor);

    @Modifying
    @Transactional
    @Query("DELETE FROM Curso c WHERE c.preco < :valor")
    int DeletarCursosComValorMenorQue(Double valor);
}
