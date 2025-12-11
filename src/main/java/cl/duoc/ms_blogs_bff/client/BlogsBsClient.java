package cl.duoc.ms_blogs_bff.client;

import cl.duoc.ms_blogs_bff.model.dto.BlogPostDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@FeignClient(name = "blogsBsClient", url = "${blogs.bs.url}")
public interface BlogsBsClient {
    @GetMapping("/blogs")
    List<BlogPostDto> getAll();

    @GetMapping("/blogs/{id}")
    BlogPostDto getById(@PathVariable("id") Long id);

    @PostMapping("/blogs")
    BlogPostDto create(@RequestBody BlogPostDto dto);

    @PutMapping("/blogs/{id}")
    BlogPostDto update(@PathVariable("id") Long id, @RequestBody BlogPostDto dto);

    @DeleteMapping("/blogs/{id}")
    void delete(@PathVariable("id") Long id);
}
