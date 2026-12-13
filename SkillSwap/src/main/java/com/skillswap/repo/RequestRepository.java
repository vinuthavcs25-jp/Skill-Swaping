package com.skillswap.repo;
import com.skillswap.model.SkillRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RequestRepository extends JpaRepository<SkillRequest,Long>{
 List<SkillRequest> findByRequesterEmailOrderByCreatedAtDesc(String email);
 List<SkillRequest> findByOfferOwnerEmailOrderByCreatedAtDesc(String email);
 long countByRequesterEmail(String email);
}
