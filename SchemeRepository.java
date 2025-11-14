package in.saasvantage.mf_screener.repository;

import in.saasvantage.mf_screener.entity.Scheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SchemeRepository extends JpaRepository<Scheme, Long> {
    
    // Basic CRUD operations are provided by JpaRepository
    Optional<Scheme> findBySchemeName(String schemeName);
    List<Scheme> findByCategoryCode(String categoryCode);
    List<Scheme> findByCategoryCodeOrderByOneYearReturnAsc(String categoryCode);
    List<Scheme> findByCategoryCodeOrderByOneYearReturnDesc(String categoryCode);





}
