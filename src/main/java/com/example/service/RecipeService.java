package com.example.service;

import com.example.model.Recipe;
import com.example.repository.RecipeRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @PostConstruct
    public void init() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = getClass().getResourceAsStream("/US_recipes_null.json");
            if (inputStream == null) {
                System.err.println("❌ JSON file not found in resources folder!");
                return;
            }

            Map<String, Recipe> map = mapper.readValue(inputStream, new TypeReference<Map<String, Recipe>>() {});
            List<Recipe> recipes = new ArrayList<>(map.values());

            recipeRepository.saveAll(recipes);
            System.out.println("✅ Loaded " + recipes.size() + " recipes into H2 database.");

        } catch (Exception e) {
            System.err.println("❌ Error loading JSON data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    public Recipe getRecipeByTitle(String title) {
        return recipeRepository.findAll()
                .stream()
                .filter(r -> r.getTitle() != null && r.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }
    public List<Recipe> searchRecipes(String keyword) {
        return recipeRepository
                .findByTitleContainingIgnoreCaseOrCuisineContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        keyword, keyword, keyword);
    }

}
