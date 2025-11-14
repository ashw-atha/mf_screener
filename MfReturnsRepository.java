package in.saasvantage.mf_screener.repository;

import in.saasvantage.mf_screener.entity.MfReturns;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MfReturnsRepository extends JpaRepository<MfReturns, Long> {
    
    @Query("SELECT r FROM MfReturns r WHERE r.schemeId = :schemeId AND r.periodType = 'YEAR' AND r.periodValue = '1'")
    Optional<MfReturns> findOneYearReturn(@Param("schemeId") Long schemeId);
    
    @Query("SELECT r FROM MfReturns r WHERE r.schemeId = :schemeId AND r.periodType = 'YEAR' AND r.periodValue = '3'")
    Optional<MfReturns> findThreeYearReturn(@Param("schemeId") Long schemeId);
    
    @Query("SELECT r FROM MfReturns r WHERE r.schemeId = :schemeId AND r.periodType = 'YEAR' AND r.periodValue = '5'")
    Optional<MfReturns> findFiveYearReturn(@Param("schemeId") Long schemeId);
    
    @Query("SELECT r FROM MfReturns r WHERE r.schemeId = :schemeId AND r.periodType = 'YEAR'")
    List<MfReturns> findAllYearlyReturns(@Param("schemeId") Long schemeId);
}
