package huan.backend.repository;

import huan.backend.entity.Job;
import huan.backend.enums.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

        Page<Job> findByCompanyId(Long companyId, Pageable pageable);

        boolean existsByCategoryId(Long categoryId);

        @Query("""
                        SELECT j FROM Job j
                        WHERE (:keyword IS NULL OR LOWER(j.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
                               OR LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%')))
                          AND (:city IS NULL OR j.city = :city)
                          AND (:categoryId IS NULL OR j.category.id = :categoryId)
                          AND (:companyId IS NULL OR j.company.id = :companyId)
                          AND (:type IS NULL OR LOWER(j.type) = LOWER(:type))
                          AND (:maxExperience IS NULL OR j.experience <= :maxExperience)
                        """)
        Page<Job> searchJobs(
                        @Param("keyword") String keyword,
                        @Param("city") City city,
                        @Param("categoryId") Long categoryId,
                        @Param("companyId") Long companyId,
                        @Param("type") String type,
                        @Param("maxExperience") Double maxExperience,
                        Pageable pageable);

        Page<Job> findByCategoryId(Long categoryId, Pageable pageable);
}
