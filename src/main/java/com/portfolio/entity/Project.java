package com.portfolio.entity;

import java.util.List;

public class Project {
    private int id;
    private String titleFr;
    private String titleEn;
    private String image;
    private String descriptionFr;
    private String descriptionEn;
    private List<String> tagsFr;
    private List<String> tagsEn;
    private String github;
    private String website;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitleFr() {
        return titleFr;
    }

    public void setTitleFr(String titleFr) {
        this.titleFr = titleFr;
    }

    public String getTitleEn() {
        return titleEn;
    }

    public void setTitleEn(String titleEn) {
        this.titleEn = titleEn;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescriptionFr() {
        return descriptionFr;
    }

    public void setDescriptionFr(String descriptionFr) {
        this.descriptionFr = descriptionFr;
    }

    public String getDescriptionEn() {
        return descriptionEn;
    }

    public void setDescriptionEn(String descriptionEn) {
        this.descriptionEn = descriptionEn;
    }

    public List<String> getTagsFr() {
        return tagsFr;
    }

    public void setTagsFr(List<String> tagsFr) {
        this.tagsFr = tagsFr;
    }

    public List<String> getTagsEn() {
        return tagsEn;
    }

    public void setTagsEn(List<String> tagsEn) {
        this.tagsEn = tagsEn;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }
}