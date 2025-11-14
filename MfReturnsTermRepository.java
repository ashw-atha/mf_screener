package in.saasvantage.mf_screener.repository;
import in.saasvantage.mf_screener.entity.MfReturnsTerm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MfReturnsTermRepository extends JpaRepository<MfReturnsTerm, Long> {

}
