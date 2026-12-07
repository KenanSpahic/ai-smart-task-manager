
package com.smartflow.category.infrastructure.persistence;

import com.smartflow.category.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    @Query("""
            SELECT CASE WHEN COUNT(c) > 0 THEN TRUE ELSE FALSE END
            FROM Category c
            WHERE c.user.id = :userId
              AND LOWER(TRIM(c.name)) = LOWER(TRIM(:name))
            """)
    boolean existsByUserIdAndNormalizedName(
            @Param("userId") UUID userId,
            @Param("name") String name
    );
}
