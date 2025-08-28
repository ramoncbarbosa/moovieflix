package br.com.magodev.moovieflix.controller;

import br.com.magodev.moovieflix.controller.request.StreamingRequest;
import br.com.magodev.moovieflix.controller.response.StreamingResponse;
import br.com.magodev.moovieflix.entity.Streaming;
import br.com.magodev.moovieflix.mapper.StreamingMapper;
import br.com.magodev.moovieflix.services.CategoryService;
import br.com.magodev.moovieflix.services.StreamingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/moovieflix/streaming")
@RequiredArgsConstructor
public class StreamingController {

    private final CategoryService categoryService;
    private final StreamingService streamingService;

    @GetMapping
    public ResponseEntity<List<StreamingResponse>> getAllStreamings(){
        return ResponseEntity.ok(streamingService.getAllStreamings()
                .stream()
                .map(StreamingMapper::toStreamingResponse)
                .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StreamingResponse> getStreamingById(@PathVariable Long id){
        return streamingService.getStreamingById(id)
                .map(streaming -> ResponseEntity.ok(StreamingMapper.toStreamingResponse(streaming)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<StreamingResponse> addStreaming(@RequestBody StreamingRequest streamingRequest){
        Streaming newStreaming = StreamingMapper.toStreaming(streamingRequest);
        Streaming saveStreaming = streamingService.addStream(newStreaming);

        return ResponseEntity.status((HttpStatus.CREATED)).body(StreamingMapper.toStreamingResponse(saveStreaming));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeStreaming(@PathVariable Long id){
        streamingService.removeStreaming(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
