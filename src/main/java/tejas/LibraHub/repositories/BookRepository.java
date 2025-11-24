package tejas.LibraHub.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tejas.LibraHub.entities.Books;

@Repository
public interface BookRepository extends JpaRepository<Books,Long> {

}
