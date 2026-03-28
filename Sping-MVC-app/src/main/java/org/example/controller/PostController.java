package org.example.controller;

import org.example.model.Post;
import org.example.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.AliasFor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {
   private final PostService service;

   @Autowired
   public PostController (PostService service) {
      this.service = service;
   }

   @GetMapping ("/api/posts")
   public List<Post> getAll() {
      return service.all();
   }

   @GetMapping ("/api/posts/{id}")
   public Post getById(@PathVariable long id) {
      return service.getById(id);
   }

   @PostMapping("/api/posts")
   public Post save(@RequestBody Post post) {
      return service.save(post);
   }

   @DeleteMapping("/api/posts/{id}")
   public void removeById(@PathVariable long id) {
      service.removeById(id);
   }

}
