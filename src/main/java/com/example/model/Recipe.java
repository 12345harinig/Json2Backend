package com.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;


import java.util.List;
import java.util.Map;
@Entity
@Table(name = "recipes")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Recipe {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

    @JsonProperty("Contient")
    private String contient;

    @JsonProperty("Country_State")
    private String country_State;

    @JsonProperty("cuisine")
    private String cuisine;

    @JsonProperty("title")
    private String title;

    @JsonProperty("URL")
    private String url;

    @JsonProperty("rating")
    private double rating;

    @JsonProperty("total_time")
    private int total_time;

    @JsonProperty("prep_time")
    private int prep_time;

    @JsonProperty("cook_time")
    private int cook_time;

    @Column(length = 1000)
    private String description;

    @Transient
    private List<String> ingredients;

    @Transient
    private List<String> instructions;

    @Transient
    private Map<String, String> nutrients;
    @JsonProperty("serves")
    private String serves;

    // -------------------- Getters and Setters --------------------

    public String getContient() {
        return contient;
    }

    public void setContient(String contient) {
        this.contient = contient;
    }

    public String getCountry_State() {
        return country_State;
    }

    public void setCountry_State(String country_State) {
        this.country_State = country_State;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getTotal_time() {
        return total_time;
    }

    public void setTotal_time(int total_time) {
        this.total_time = total_time;
    }

    public int getPrep_time() {
        return prep_time;
    }

    public void setPrep_time(int prep_time) {
        this.prep_time = prep_time;
    }

    public int getCook_time() {
        return cook_time;
    }

    public void setCook_time(int cook_time) {
        this.cook_time = cook_time;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }
}


