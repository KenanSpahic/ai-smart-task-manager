
package com.smartflow.category.application;

import com.smartflow.category.domain.Category;
import com.smartflow.category.infrastructure.persistence.CategoryRepository;
import com.smartflow.user.domain.User;
import com.smartflow.user.infrastructure.persistence.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CategoryService(
            CategoryRepository categoryRepository,
            UserRepository userRepository
    ) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Category createCategory(String name, UUID userId) {

        // 1. Validate category name
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Category name must not be empty."
            );
        }

        if (name.length() > 50) {
            throw new IllegalArgumentException(
                    "Category name must not exceed 50 characters."
            );
        }

        // 2. Find the user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "User not found with ID: " + userId
                ));

        // 3. Check for duplicate category
        boolean alreadyExists =
                categoryRepository.existsByUserIdAndNormalizedName(userId, name);

        if (alreadyExists) {
            throw new IllegalStateException(
                    "A category with this name already exists for this user."
            );
        }

        // 4. Create and persist the category
        Category category = new Category(name, user);

        return categoryRepository.save(category);
    }
}