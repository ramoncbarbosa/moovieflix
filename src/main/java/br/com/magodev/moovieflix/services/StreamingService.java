package br.com.magodev.moovieflix.services;

import br.com.magodev.moovieflix.entity.Streaming;
import br.com.magodev.moovieflix.repository.StreamingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StreamingService {
    private final StreamingRepository streamingRepository;

    public List<Streaming> getAllStreamings(){
        return streamingRepository.findAll();
    }

    public Optional<Streaming> getStreamingById(Long id){
        return streamingRepository.findById(id);
    }

    public Streaming addStream(Streaming streaming){
        return streamingRepository.save(streaming);
    }

    public void removeStreaming(Long id){
        Streaming streaming = streamingRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Streaming com o ID: " + id + " nao encontrado"));

        streamingRepository.delete(streaming);
    }
}
