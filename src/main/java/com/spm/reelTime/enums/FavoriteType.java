package com.spm.reelTime.enums;

public enum FavoriteType {
    MOVIE("MOVIE"),
    TV_SHOW("TV_SHOW");

    private final String description;

    FavoriteType(final String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
