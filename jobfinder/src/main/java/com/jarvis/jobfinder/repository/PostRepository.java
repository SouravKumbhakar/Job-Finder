package com.jarvis.jobfinder.repository;

import com.jarvis.jobfinder.models.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PostRepository extends MongoRepository<Post, String>
{
 // MongoDB has client side field encryption i.e when [data] comes from the server side to mongoDB it got encrypted
}
