package com.example.repository;

import com.example.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    // Search across multiple fields (title, cuisine, description)
    List<Recipe> findByTitleContainingIgnoreCaseOrCuisineContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String titleKeyword, String cuisineKeyword, String descriptionKeyword);
}
