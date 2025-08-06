package ac.unsia.spk_vendor_it.repository;

import ac.unsia.spk_vendor_it.entity.SubCriteria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface WeightCriteriaRepository extends JpaRepository<SubCriteria, String>, JpaSpecificationExecutor<SubCriteria> {
}
