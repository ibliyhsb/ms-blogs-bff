package cl.duoc.ms_blogs_bff.service;

import cl.duoc.ms_blogs_bff.client.BlogsBsClient;
import cl.duoc.ms_blogs_bff.model.dto.BlogPostDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    private final BlogsBsClient client;

    public BlogService(BlogsBsClient client) {
        this.client = client;
    }

    public List<BlogPostDto> getAll() {
        return client.getAll();
    }

    public BlogPostDto getById(Long id) {
        return client.getById(id);
    }

    public BlogPostDto create(BlogPostDto dto) {
        return client.create(dto);
    }

    public BlogPostDto update(Long id, BlogPostDto dto) {
        return client.update(id, dto);
    }

    public void delete(Long id) {
        client.delete(id);
    }
}
