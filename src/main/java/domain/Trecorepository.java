package domain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;
@Repository
public interface Trecorepository extends JpaRepository<Repository, Long> {
    Optional<Treco> findByNomeIgnoreCase (String nome);

}
