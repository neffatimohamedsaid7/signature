import com.spring.signature.repository.DocumentRepository;


import com.spring.signature.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    // Add custom queries if needed
}
