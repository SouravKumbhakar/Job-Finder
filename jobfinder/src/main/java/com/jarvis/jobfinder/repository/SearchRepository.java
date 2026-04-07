package com.jarvis.jobfinder.repository;

import com.jarvis.jobfinder.models.Post;

import java.util.List;

public interface SearchRepository {
    List<Post> findByText(String text);
}
