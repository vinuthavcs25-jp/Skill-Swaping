package com.skillswap.repo;
import com.skillswap.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OfferRepository extends JpaRepository<SkillOffer,Long>{
 List<SkillOffer> findAllByOrderByCreatedAtDesc();
 List<SkillOffer> findByOwnerEmailOrderByCreatedAtDesc(String email);
 List<SkillOffer> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCaseOrderByCreatedAtDesc(String title,String category);
}
