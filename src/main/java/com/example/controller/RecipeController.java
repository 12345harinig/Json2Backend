package com.example.controller;

import com.example.model.Recipe;
import com.example.service.RecipeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@CrossOrigin("*")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    // 🔹 Health check
    @GetMapping("/")
    public String home() {
        return "✅ Recipe API is running! Try /api/recipes";
    }

    // 🔹 All recipes
    @GetMapping("")
    public List<Recipe> getAllRecipes() {
        return recipeService.getAllRecipes();
    }

    // 🔹 By title
    @GetMapping("/{title}")
    public Recipe getRecipeByTitle(@PathVariable String title) {
        return recipeService.getRecipeByTitle(title);
    }

    // 🔹 By cuisine
 
    // 🔹 By rating
    @GetMapping("/search")
    public List<Recipe> searchRecipes(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false, defaultValue = "0") double minRating) {

        List<Recipe> recipes = recipeService.searchRecipes(keyword != null ? keyword : "");

        return recipes.stream()
                .filter(r -> r.getRating() >= minRating)
                .toList();
    }

    

}
