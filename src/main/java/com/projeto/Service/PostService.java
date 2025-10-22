package com.projeto.Service;


import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projeto.Dto.PostDTO;
import com.projeto.Model.Post;
import com.projeto.Repository.PostRepository;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private ModelMapper mapper;
    
    public Post criarPost(PostDTO dto) {
    	Post post = mapper.map(dto, Post.class);	
        Post salvo = postRepository.save(post);
        return salvo;
    }

    public List<Post> listarTodos() {
        return postRepository.findAll()
                .stream()
                .collect(Collectors.toList());
    }

    public Post buscarPorId(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post não encontrado"));
        return post;
    }

    public void deletarPost(Long id) {
        if (!postRepository.existsById(id)) {
            throw new RuntimeException("Post não encontrado");
        }
        postRepository.deleteById(id);
    }

}
